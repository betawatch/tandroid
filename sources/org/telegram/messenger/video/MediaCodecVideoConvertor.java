package org.telegram.messenger.video;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.os.Build;
import android.os.SystemClock;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class MediaCodecVideoConvertor {
    private static final int MAX_DECODER_INPUTS_PER_LOOP = 8;
    private static final int MEDIACODEC_TIMEOUT_DEFAULT = 2500;
    private static final int MEDIACODEC_TIMEOUT_INCREASED = 22000;
    private static final int PROCESSOR_TYPE_INTEL = 2;
    private static final int PROCESSOR_TYPE_MTK = 3;
    private static final int PROCESSOR_TYPE_OTHER = 0;
    private static final int PROCESSOR_TYPE_QCOM = 1;
    private static final int PROCESSOR_TYPE_SEC = 4;
    private static final int PROCESSOR_TYPE_TI = 5;
    private s17 callback;
    private long endPresentationTime;
    private MediaExtractor extractor;
    private boolean forceAvc;
    private boolean legacyCodecSetup;
    private Muxer muxer;
    private String outputMimeType;

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public class ConversionCanceledException extends RuntimeException {
        public ConversionCanceledException() {
            super("canceled conversion");
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class ConvertVideoParams {
        int account;
        long avatarStartTime;
        String backgroundPath;
        int bitrate;
        String blurPath;
        File cacheFile;
        s17 callback;
        pp2 collage;
        ArrayList<azc> collageParts;
        d17 cropState;
        long duration;
        long endTime;
        int framerate;
        Integer gradientBottomColor;
        Integer gradientTopColor;
        brb hdrInfo;
        boolean isDark;
        boolean isPhoto;
        boolean isRound;
        boolean isSecret;
        boolean isSticker;
        boolean isStory;
        ArrayList<zyc> mediaEntities;
        String messagePath;
        String messageVideoMaskPath;
        boolean muted;
        boolean needCompress;
        int originalBitrate;
        int originalHeight;
        int originalWidth;
        String paintPath;
        int resultHeight;
        int resultWidth;
        int rotationValue;
        n17 savedFilterState;
        public ArrayList<MixedSoundInfo> soundInfos = new ArrayList<>();
        long startTime;
        long videoOffset;
        String videoPath;
        float volume;
        long wallpaperPeerId;

        private ConvertVideoParams() {
        }

        public static ConvertVideoParams of(String str, File file, long j, int i, boolean z, int i2, int i3, int i4, int i5, int i6, int i7, int i8, long j2, long j3, long j4, boolean z2, long j5, s17 s17Var, bzc bzcVar) {
            ConvertVideoParams convertVideoParams = new ConvertVideoParams();
            convertVideoParams.videoPath = str;
            convertVideoParams.videoOffset = j;
            convertVideoParams.cacheFile = file;
            convertVideoParams.rotationValue = i;
            convertVideoParams.isSecret = z;
            convertVideoParams.originalWidth = i2;
            convertVideoParams.originalHeight = i3;
            convertVideoParams.resultWidth = i4;
            convertVideoParams.resultHeight = i5;
            convertVideoParams.framerate = i6;
            convertVideoParams.bitrate = i7;
            convertVideoParams.originalBitrate = i8;
            convertVideoParams.startTime = j2;
            convertVideoParams.endTime = j3;
            convertVideoParams.avatarStartTime = j4;
            convertVideoParams.needCompress = z2;
            convertVideoParams.duration = j5;
            convertVideoParams.savedFilterState = bzcVar.B;
            convertVideoParams.paintPath = bzcVar.C;
            convertVideoParams.blurPath = bzcVar.D;
            convertVideoParams.mediaEntities = bzcVar.H;
            convertVideoParams.isPhoto = bzcVar.J;
            convertVideoParams.cropState = bzcVar.I;
            convertVideoParams.isRound = bzcVar.s;
            convertVideoParams.callback = s17Var;
            convertVideoParams.gradientTopColor = bzcVar.Q;
            convertVideoParams.gradientBottomColor = bzcVar.R;
            convertVideoParams.muted = bzcVar.u;
            convertVideoParams.volume = bzcVar.v;
            convertVideoParams.isStory = bzcVar.K;
            convertVideoParams.hdrInfo = bzcVar.L;
            convertVideoParams.isDark = bzcVar.T;
            convertVideoParams.wallpaperPeerId = bzcVar.U;
            convertVideoParams.account = bzcVar.S;
            convertVideoParams.messagePath = bzcVar.E;
            convertVideoParams.messageVideoMaskPath = bzcVar.F;
            convertVideoParams.backgroundPath = bzcVar.G;
            convertVideoParams.isSticker = bzcVar.O;
            convertVideoParams.collage = bzcVar.M;
            convertVideoParams.collageParts = bzcVar.N;
            return convertVideoParams;
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    private class DecoderFeeder extends Thread {
        private ByteBuffer audioBuffer;
        private final int audioIndex;
        private final int audioTrackIndex;
        private final MediaCodec decoder;
        private final float durationS;
        private final long endTime;
        volatile Throwable error;
        private final MediaExtractor extractor;
        private int maxBufferSize;
        private final Muxer muxer;
        private final long startTime;
        volatile boolean stopFeeding;
        private final int videoIndex;

        public DecoderFeeder(MediaExtractor mediaExtractor, MediaCodec mediaCodec, int i, int i2, Muxer muxer, int i3, long j, long j2, float f, ByteBuffer byteBuffer, int i4) {
            super("DecoderFeeder");
            this.extractor = mediaExtractor;
            this.decoder = mediaCodec;
            this.videoIndex = i;
            this.audioIndex = i2;
            this.muxer = muxer;
            this.audioTrackIndex = i3;
            this.startTime = j;
            this.endTime = j2;
            this.durationS = f;
            this.audioBuffer = byteBuffer;
            this.maxBufferSize = i4;
        }

        public void finish() {
            this.stopFeeding = true;
            boolean z = false;
            while (isAlive()) {
                try {
                    join();
                } catch (InterruptedException unused) {
                    z = true;
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
            while (!this.stopFeeding) {
                try {
                    if (MediaCodecVideoConvertor.this.callback != null && ((bzc) ((u90) MediaCodecVideoConvertor.this.callback).b).W) {
                        return;
                    }
                    int sampleTrackIndex = this.extractor.getSampleTrackIndex();
                    if (sampleTrackIndex == this.videoIndex) {
                        int dequeueInputBuffer = this.decoder.dequeueInputBuffer(2500L);
                        if (dequeueInputBuffer >= 0) {
                            int readSampleData = this.extractor.readSampleData(this.decoder.getInputBuffer(dequeueInputBuffer), 0);
                            MediaCodec mediaCodec = this.decoder;
                            if (readSampleData < 0) {
                                mediaCodec.queueInputBuffer(dequeueInputBuffer, 0, 0, 0L, 4);
                                return;
                            } else {
                                mediaCodec.queueInputBuffer(dequeueInputBuffer, 0, readSampleData, this.extractor.getSampleTime(), 0);
                                this.extractor.advance();
                            }
                        } else {
                            continue;
                        }
                    } else {
                        int i = this.audioIndex;
                        if (i == -1 || sampleTrackIndex != i) {
                            if (sampleTrackIndex == -1) {
                                while (!this.stopFeeding) {
                                    int dequeueInputBuffer2 = this.decoder.dequeueInputBuffer(2500L);
                                    if (dequeueInputBuffer2 >= 0) {
                                        this.decoder.queueInputBuffer(dequeueInputBuffer2, 0, 0, 0L, 4);
                                        return;
                                    }
                                }
                                return;
                            }
                            return;
                        }
                        if (Build.VERSION.SDK_INT >= 28) {
                            long sampleSize = this.extractor.getSampleSize();
                            if (sampleSize > this.maxBufferSize) {
                                int i2 = (int) (sampleSize + 1024);
                                this.maxBufferSize = i2;
                                this.audioBuffer = ByteBuffer.allocateDirect(i2);
                            }
                        }
                        int readSampleData2 = this.extractor.readSampleData(this.audioBuffer, 0);
                        bufferInfo.size = readSampleData2;
                        if (readSampleData2 < 0) {
                            return;
                        }
                        bufferInfo.presentationTimeUs = this.extractor.getSampleTime();
                        this.extractor.advance();
                        if (bufferInfo.size > 0) {
                            long j = this.endTime;
                            if (j < 0 || bufferInfo.presentationTimeUs < j) {
                                bufferInfo.offset = 0;
                                bufferInfo.flags = this.extractor.getSampleFlags();
                                this.muxer.writeSampleAndReport(this.audioTrackIndex, this.audioBuffer, bufferInfo, false, bufferInfo.presentationTimeUs - this.startTime, MediaCodecVideoConvertor.this.callback, this.durationS);
                            }
                        }
                    }
                } catch (Throwable th) {
                    this.error = th;
                    return;
                }
            }
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    private final class EncoderDrainer extends Thread {
        private static final long DRAIN_TIMEOUT_US = 10000;
        private volatile Throwable error;
        private final EncoderOutput output;
        private volatile boolean stopped;

        public EncoderDrainer(EncoderOutput encoderOutput) {
            super("EncoderDrainer");
            this.output = encoderOutput;
        }

        public void finish() {
            this.stopped = true;
            boolean z = false;
            while (isAlive()) {
                try {
                    join();
                } catch (InterruptedException unused) {
                    z = true;
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }

        public void rethrowError() {
            Throwable th = this.error;
            if (th == null) {
                return;
            }
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            qac.k(th);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (!this.stopped && !this.output.isDone()) {
                try {
                    this.output.drain(10000L);
                } catch (Throwable th) {
                    if (this.error == null) {
                        this.error = th;
                    }
                    this.output.discardFromNowOn();
                    if (th instanceof IllegalStateException) {
                        SystemClock.sleep(10L);
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    private final class EncoderOutput {
        private boolean discard;
        private volatile boolean done;
        private final float durationS;
        private final MediaCodec encoder;
        private final int height;
        private final Muxer muxer;
        private int prependHeaderSize;
        private final long startTime;
        private final int width;
        private final MediaCodec.BufferInfo info = new MediaCodec.BufferInfo();
        private int trackIndex = -5;
        private boolean firstEncode = true;

        public EncoderOutput(MediaCodec mediaCodec, Muxer muxer, int i, int i2, long j, float f) {
            this.encoder = mediaCodec;
            this.muxer = muxer;
            this.width = i;
            this.height = i2;
            this.startTime = j;
            this.durationS = f;
        }

        public void discardFromNowOn() {
            this.discard = true;
        }

        public boolean drain(long j) {
            ByteBuffer byteBuffer;
            ByteBuffer byteBuffer2;
            int dequeueOutputBuffer = this.encoder.dequeueOutputBuffer(this.info, j);
            if (dequeueOutputBuffer == -1) {
                return false;
            }
            if (dequeueOutputBuffer == -3) {
                return true;
            }
            if (dequeueOutputBuffer == -2) {
                MediaFormat outputFormat = this.encoder.getOutputFormat();
                if (this.trackIndex == -5 && outputFormat != null) {
                    this.trackIndex = this.muxer.addTrack(outputFormat, false);
                    if (outputFormat.containsKey("prepend-sps-pps-to-idr-frames") && outputFormat.getInteger("prepend-sps-pps-to-idr-frames") == 1) {
                        ByteBuffer byteBuffer3 = outputFormat.getByteBuffer("csd-0");
                        ByteBuffer byteBuffer4 = outputFormat.getByteBuffer("csd-1");
                        this.prependHeaderSize = (byteBuffer3 == null ? 0 : byteBuffer3.limit()) + (byteBuffer4 != null ? byteBuffer4.limit() : 0);
                    }
                }
                return true;
            }
            if (dequeueOutputBuffer < 0) {
                hr4.g(bxb.i(dequeueOutputBuffer, "unexpected result from encoder.dequeueOutputBuffer: "));
                return false;
            }
            ByteBuffer outputBuffer = this.encoder.getOutputBuffer(dequeueOutputBuffer);
            if (outputBuffer == null) {
                hr4.g(pl4.p(dequeueOutputBuffer, "encoderOutputBuffer ", " was null"));
                return false;
            }
            MediaCodec.BufferInfo bufferInfo = this.info;
            int i = bufferInfo.size;
            if (i > 1 && !this.discard) {
                int i2 = bufferInfo.flags;
                if ((i2 & 2) == 0) {
                    int i3 = this.prependHeaderSize;
                    if (i3 != 0 && (i2 & 1) != 0) {
                        bufferInfo.offset += i3;
                        bufferInfo.size = i - i3;
                    }
                    if (this.firstEncode && (i2 & 1) != 0) {
                        MediaCodecVideoConvertor.cutOfNalData(MediaCodecVideoConvertor.this.outputMimeType, outputBuffer, this.info);
                        this.firstEncode = false;
                    }
                    Muxer muxer = this.muxer;
                    int i4 = this.trackIndex;
                    MediaCodec.BufferInfo bufferInfo2 = this.info;
                    muxer.writeSampleAndReport(i4, outputBuffer, bufferInfo2, true, bufferInfo2.presentationTimeUs - this.startTime, MediaCodecVideoConvertor.this.callback, this.durationS);
                } else if (this.trackIndex == -5) {
                    byte[] bArr = new byte[i];
                    outputBuffer.limit(bufferInfo.offset + i);
                    outputBuffer.position(this.info.offset);
                    outputBuffer.get(bArr);
                    for (int i5 = this.info.size - 1; i5 >= 0 && i5 > 3; i5--) {
                        if (bArr[i5] == 1 && bArr[i5 - 1] == 0 && bArr[i5 - 2] == 0) {
                            int i6 = i5 - 3;
                            if (bArr[i6] == 0) {
                                byteBuffer = ByteBuffer.allocate(i6);
                                byteBuffer2 = ByteBuffer.allocate(this.info.size - i6);
                                byteBuffer.put(bArr, 0, i6).position(0);
                                byteBuffer2.put(bArr, i6, this.info.size - i6).position(0);
                                break;
                            }
                        }
                    }
                    byteBuffer = null;
                    byteBuffer2 = null;
                    MediaFormat createVideoFormat = MediaFormat.createVideoFormat(MediaCodecVideoConvertor.this.outputMimeType, this.width, this.height);
                    if (byteBuffer != null && byteBuffer2 != null) {
                        createVideoFormat.setByteBuffer("csd-0", byteBuffer);
                        createVideoFormat.setByteBuffer("csd-1", byteBuffer2);
                    }
                    this.trackIndex = this.muxer.addTrack(createVideoFormat, false);
                }
            }
            boolean z = (this.info.flags & 4) != 0;
            this.encoder.releaseOutputBuffer(dequeueOutputBuffer, false);
            if (z) {
                this.done = true;
            }
            return true;
        }

        public int getTrackIndex() {
            return this.trackIndex;
        }

        public boolean isDone() {
            return this.done;
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class MixedSoundInfo {
        final String audioFile;
        public long audioOffset;
        public long duration;
        public long startTime;
        public float volume = 1.0f;

        public MixedSoundInfo(String str) {
            this.audioFile = str;
        }
    }

    private static boolean acceptsSize(MediaCodecInfo mediaCodecInfo, String str, int i, int i2) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        try {
            videoCapabilities = mediaCodecInfo.getCapabilitiesForType(str).getVideoCapabilities();
        } catch (Exception unused) {
        }
        if (videoCapabilities == null) {
            return true;
        }
        int i3 = ((i + 15) / 16) << 4;
        int i4 = ((i2 + 15) / 16) << 4;
        if (!videoCapabilities.isSizeSupported(i, i2) && !videoCapabilities.isSizeSupported(i2, i) && !videoCapabilities.isSizeSupported(i3, i4)) {
            if (!videoCapabilities.isSizeSupported(i4, i3)) {
                return false;
            }
        }
        return true;
    }

    private static void applyAudioInputs(ArrayList<MixedSoundInfo> arrayList, ArrayList<z20> arrayList2) {
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                MixedSoundInfo mixedSoundInfo = arrayList.get(i);
                try {
                    a45 a45Var = new a45(mixedSoundInfo.audioFile);
                    AudioDecoder audioDecoder = a45Var.b;
                    a45Var.a = Math.max(0.0f, Math.min(mixedSoundInfo.volume, 1.0f));
                    long j = mixedSoundInfo.startTime;
                    if (j > 0) {
                        if (j < 0) {
                            j = 0;
                        }
                        a45Var.d = j;
                    }
                    long j2 = mixedSoundInfo.audioOffset;
                    if (j2 > 0) {
                        audioDecoder.setStartTimeUs(j2);
                    } else {
                        j2 = 0;
                    }
                    long j3 = mixedSoundInfo.duration;
                    if (j3 > 0) {
                        audioDecoder.setEndTimeUs(j2 + j3);
                    }
                    arrayList2.add(a45Var);
                } catch (Exception e) {
                    rk4.g(e, true);
                }
            }
        }
    }

    private void checkConversionCanceled() {
        s17 s17Var = this.callback;
        if (s17Var != null && ((bzc) ((u90) s17Var).b).W) {
            throw new ConversionCanceledException();
        }
    }

    /*  JADX ERROR: NullPointerException in pass: ConstructorVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.RegisterArg.sameRegAndSVar(jadx.core.dex.instructions.args.InsnArg)" because "resultArg" is null
        	at jadx.core.dex.visitors.MoveInlineVisitor.processMove(MoveInlineVisitor.java:52)
        	at jadx.core.dex.visitors.MoveInlineVisitor.moveInline(MoveInlineVisitor.java:41)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:43)
        */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 8 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 9 */
    private boolean convertVideoInternal(
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r138v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:238)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:223)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:168)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:401)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:284)
        	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
        	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
        	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
        	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
        	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
        	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:297)
        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:286)
        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:270)
        	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:161)
        	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:103)
        	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
        	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
        	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
        	at jadx.core.ProcessClass.process(ProcessClass.java:79)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
        */
    /*  JADX ERROR: NullPointerException in pass: ConstructorVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.RegisterArg.sameRegAndSVar(jadx.core.dex.instructions.args.InsnArg)" because "resultArg" is null
        	at jadx.core.dex.visitors.MoveInlineVisitor.processMove(MoveInlineVisitor.java:52)
        	at jadx.core.dex.visitors.MoveInlineVisitor.moveInline(MoveInlineVisitor.java:41)
        */

    private MediaCodec createEncoderForMimeType() {
        MediaCodec createEncoderByType;
        if (!this.outputMimeType.equals("video/hevc") || Build.VERSION.SDK_INT < 29) {
            if (this.outputMimeType.equals("video/hevc")) {
                this.outputMimeType = "video/avc";
            }
            createEncoderByType = MediaCodec.createEncoderByType(this.outputMimeType);
        } else {
            String l = xwa.l();
            createEncoderByType = l != null ? MediaCodec.createByCodecName(l) : null;
        }
        if (createEncoderByType != null || !this.outputMimeType.equals("video/hevc")) {
            return createEncoderByType;
        }
        this.outputMimeType = "video/avc";
        return MediaCodec.createEncoderByType("video/avc");
    }

    private static String createFragmentShader(int i, int i2, int i3, int i4, boolean z, int i5, boolean z2) {
        int i6;
        int i7;
        if (z2) {
            i7 = i3;
            i6 = i4;
        } else {
            i6 = i3;
            i7 = i4;
        }
        float f = i;
        float f2 = f / i6;
        float f3 = i2;
        float f4 = f3 / i7;
        int i8 = 1;
        int max = Math.max(1, Math.round(f2));
        int max2 = Math.max(1, Math.round(f4));
        if (xwa.o() <= 1) {
            max2 = 1;
        } else {
            i8 = max;
        }
        int min = Math.min(i5, i8);
        int min2 = Math.min(i5, max2);
        float f5 = f2 / min;
        float f6 = f4 / min2;
        float f7 = (-(min - 1)) / 2.0f;
        float f8 = (-(min2 - 1)) / 2.0f;
        if ((min & 1) == 0) {
            f7 += 0.01f;
        }
        if ((min2 & 1) == 0) {
            f8 += 0.01f;
        }
        StringBuilder p = yw2.p("source size ", i, "x", i2, "    dest size ");
        yw2.w(p, i3, "x", i4, "   rotated ");
        p.append(z2);
        p.append("   ratio ");
        p.append(f2);
        p.append("x");
        p.append(f4);
        p.append("   samples ");
        p.append(min);
        p.append("x");
        p.append(min2);
        p.append("   kernel scale ");
        p.append(f5);
        p.append("x");
        p.append(f6);
        rk4.b(p.toString());
        String glslFloat = glslFloat(f7);
        String glslFloat2 = glslFloat(f8);
        String glslFloat3 = glslFloat(f5);
        String glslFloat4 = glslFloat(f6);
        String glslFloat5 = glslFloat(min * min2);
        String glslFloat6 = glslFloat(1.0f / f);
        String glslFloat7 = glslFloat(1.0f / f3);
        StringBuilder m = bxb.m(z ? "#extension GL_OES_EGL_image_external : require\nuniform samplerExternalOES sTexture;\n" : "uniform sampler2D sTexture;\n", "precision highp float;\nvarying vec2 vTextureCoord;\nconst float offsetX = ", glslFloat, ";\nconst float offsetY = ", glslFloat2);
        jz6.w(m, ";\nconst float kernelScaleX = ", glslFloat3, ";\nconst float kernelScaleY = ", glslFloat4);
        jz6.w(m, ";\nconst float weightsum = ", glslFloat5, ";\nconst float pixelSizeX = ", glslFloat6);
        m.append(";\nconst float pixelSizeY = ");
        m.append(glslFloat7);
        m.append(";\nvoid main() {\n    vec3 accumulation = vec3(0.0);\n    for (int i = 0; i < ");
        m.append(min);
        m.append("; ++i) {\n        for (int j = 0; j < ");
        m.append(min2);
        m.append("; ++j) {\n            float x = (offsetX + float(i)) * kernelScaleX;\n            float y = (offsetY + float(j)) * kernelScaleY;\n            vec2 uv = vTextureCoord + vec2(\n                    x * pixelSizeX,\n                    y * pixelSizeY\n            );\n            accumulation += texture2D(sTexture, uv).rgb;\n        }\n    }\n    gl_FragColor = vec4(accumulation / weightsum, 1.0);\n}\n");
        return m.toString();
    }

    public static void cutOfNalData(String str, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        int i = str.equals("video/hevc") ? 3 : 1;
        if (bufferInfo.size > 100) {
            byteBuffer.position(bufferInfo.offset);
            byte[] bArr = new byte[100];
            byteBuffer.get(bArr);
            int i2 = 0;
            for (int i3 = 0; i3 < 96; i3++) {
                if (bArr[i3] == 0 && bArr[i3 + 1] == 0 && bArr[i3 + 2] == 0 && bArr[i3 + 3] == 1 && (i2 = i2 + 1) > i) {
                    bufferInfo.offset += i3;
                    bufferInfo.size -= i3;
                    return;
                }
            }
        }
    }

    private MediaCodec getDecoderByFormat(MediaFormat mediaFormat) {
        MediaCodec mediaCodec = null;
        if (mediaFormat == null) {
            hr4.g("getDecoderByFormat: format is null");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        String string = mediaFormat.getString("mime");
        arrayList.add(string);
        if ("video/dolby-vision".equals(string)) {
            arrayList.add("video/hevc");
            arrayList.add("video/avc");
        }
        Exception exc = null;
        while (!arrayList.isEmpty()) {
            try {
                String str = (String) arrayList.remove(0);
                mediaFormat.setString("mime", str);
                return MediaCodec.createDecoderByType(str);
            } catch (Exception e) {
                if (exc == null) {
                    exc = e;
                }
            }
        }
        qac.k(exc);
        return mediaCodec;
    }

    private static String glslFloat(float f) {
        boolean z = f < 0.0f;
        if (z) {
            f = -f;
        }
        long round = Math.round(f * 1000000.0f);
        long j = round / 1000000;
        long j2 = round % 1000000;
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append('-');
        }
        sb.append(j);
        sb.append('.');
        String valueOf = String.valueOf(j2);
        for (int length = valueOf.length(); length < 6; length++) {
            sb.append('0');
        }
        sb.append(valueOf);
        return sb.toString();
    }

    private static String hdrFragmentShader(int i, int i2, int i3, int i4, boolean z, brb brbVar, int i5, boolean z2) {
        int i6;
        int i7;
        if (!z) {
            return createFragmentShader(i, i2, i3, i4, false, i5, z2);
        }
        if (z2) {
            i7 = i3;
            i6 = i4;
        } else {
            i6 = i3;
            i7 = i4;
        }
        float f = i;
        float f2 = f / i6;
        float f3 = i2;
        float f4 = f3 / i7;
        int max = Math.max(1, Math.round(f2));
        int max2 = Math.max(1, Math.round(f4));
        if (xwa.o() <= 1) {
            max = 1;
            max2 = 1;
        }
        int min = Math.min(i5, max);
        int min2 = Math.min(i5, max2);
        float f5 = f2 / min;
        float f6 = f4 / min2;
        float f7 = (-(min - 1)) / 2.0f;
        float f8 = (-(min2 - 1)) / 2.0f;
        if ((min & 1) == 0) {
            f7 += 0.01f;
        }
        if ((min2 & 1) == 0) {
            f8 += 0.01f;
        }
        StringBuilder p = yw2.p("HDR source size ", i, "x", i2, "    dest size ");
        yw2.w(p, i3, "x", i4, "   rotated ");
        p.append(z2);
        p.append("   ratio ");
        p.append(f2);
        p.append("x");
        p.append(f4);
        p.append("   samples ");
        p.append(min);
        p.append("x");
        p.append(min2);
        p.append("   kernel scale ");
        p.append(f5);
        p.append("x");
        p.append(f6);
        rk4.b(p.toString());
        String glslFloat = glslFloat(f7);
        String glslFloat2 = glslFloat(f8);
        String glslFloat3 = glslFloat(f5);
        String glslFloat4 = glslFloat(f6);
        String glslFloat5 = glslFloat(min * min2);
        String glslFloat6 = glslFloat(1.0f / f);
        String glslFloat7 = glslFloat(1.0f / f3);
        String z22 = brbVar.a() == 1 ? cn.z2(null, R.raw.hdr2sdr_hlg) : cn.z2(null, R.raw.hdr2sdr_pq);
        StringBuilder sb = new StringBuilder();
        sb.append(z22);
        sb.append("\nvarying vec2 vTextureCoord;\nconst float offsetX = ");
        sb.append(glslFloat);
        sb.append(";\nconst float offsetY = ");
        sb.append(glslFloat2);
        jz6.w(sb, ";\nconst float kernelScaleX = ", glslFloat3, ";\nconst float kernelScaleY = ", glslFloat4);
        jz6.w(sb, ";\nconst float weightsum = ", glslFloat5, ";\nconst float pixelSizeX = ", glslFloat6);
        sb.append(";\nconst float pixelSizeY = ");
        sb.append(glslFloat7);
        sb.append(";\nvoid main() {\n    vec3 accumulation = vec3(0.0);\n    for (int i = 0; i < ");
        sb.append(min);
        sb.append("; ++i) {\n        for (int j = 0; j < ");
        sb.append(min2);
        sb.append("; ++j) {\n            float x = (offsetX + float(i)) * kernelScaleX;\n            float y = (offsetY + float(j)) * kernelScaleY;\n            vec2 uv = vTextureCoord + vec2(\n                    x * pixelSizeX,\n                    y * pixelSizeY\n            );\n            accumulation += TEX(uv).rgb;\n        }\n    }\n    gl_FragColor = vec4(accumulation / weightsum, 1.0);\n}\n");
        return sb.toString();
    }

    private boolean isMediatekAvcEncoder(MediaCodec mediaCodec) {
        return mediaCodec.getName().equals("c2.mtk.avc.encoder");
    }

    private static boolean isSocModel(String... strArr) {
        String str;
        if (Build.VERSION.SDK_INT < 31) {
            return false;
        }
        for (String str2 : strArr) {
            str = Build.SOC_MODEL;
            if (str2.equals(str)) {
                return true;
            }
        }
        return false;
    }

    private static boolean isSoftwareOnly(MediaCodecInfo mediaCodecInfo) {
        if (Build.VERSION.SDK_INT >= 29) {
            return mediaCodecInfo.isSoftwareOnly();
        }
        String lowerCase = mediaCodecInfo.getName().toLowerCase();
        if (lowerCase.startsWith("omx.google.") || lowerCase.startsWith("omx.ffmpeg.")) {
            return true;
        }
        if ((lowerCase.startsWith("omx.sec.") && lowerCase.contains(".sw.")) || lowerCase.equals("omx.qcom.video.decoder.hevcswvdec") || lowerCase.startsWith("c2.android.") || lowerCase.startsWith("c2.google.")) {
            return true;
        }
        return (lowerCase.startsWith("omx.") || lowerCase.startsWith("c2.")) ? false : true;
    }

    private static void limitBitrate(MediaCodec mediaCodec, String str, MediaFormat mediaFormat, int i) {
        try {
            MediaCodecInfo.VideoCapabilities videoCapabilities = mediaCodec.getCodecInfo().getCapabilitiesForType(str).getVideoCapabilities();
            if (videoCapabilities != null) {
                i = Math.min(i, videoCapabilities.getBitrateRange().getUpper().intValue());
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
        mediaFormat.setInteger("bitrate", i);
        if (mediaFormat.containsKey("max-bitrate")) {
            mediaFormat.setInteger("max-bitrate", i);
        }
    }

    private static ArrayList<String> otherCodecs(String str, boolean z, String str2, int i, int i2, boolean z2) {
        String str3;
        ArrayList<String> arrayList = new ArrayList<>();
        ArrayList arrayList2 = new ArrayList();
        try {
            for (MediaCodecInfo mediaCodecInfo : new MediaCodecList(0).getCodecInfos()) {
                if (mediaCodecInfo.isEncoder() == z && !mediaCodecInfo.getName().equals(str2) && !mediaCodecInfo.getName().endsWith(".secure") && (Build.VERSION.SDK_INT < 29 || !mediaCodecInfo.isAlias())) {
                    String[] supportedTypes = mediaCodecInfo.getSupportedTypes();
                    int length = supportedTypes.length;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= length) {
                            str3 = null;
                            break;
                        }
                        str3 = supportedTypes[i3];
                        if (str3.equalsIgnoreCase(str)) {
                            break;
                        }
                        i3++;
                    }
                    if (str3 != null) {
                        MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(str3);
                        if (!capabilitiesForType.isFeatureRequired("secure-playback") && !capabilitiesForType.isFeatureRequired("tunneled-playback") && acceptsSize(mediaCodecInfo, str3, i, i2)) {
                            if (isSoftwareOnly(mediaCodecInfo)) {
                                arrayList2.add(mediaCodecInfo.getName());
                            } else {
                                arrayList.add(mediaCodecInfo.getName());
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
        if (!z2) {
            arrayList.addAll(arrayList2);
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x0114, code lost:
    
        if (r14[r4 + 3] != 1) goto L72;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private long readAndWriteTracks(MediaExtractor mediaExtractor, Muxer muxer, MediaCodec.BufferInfo bufferInfo, long j, long j2, long j3, File file, boolean z) {
        float f;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        boolean z2;
        s17 s17Var;
        byte[] array;
        int i7;
        int i8;
        int i9;
        int i10 = 0;
        int r = MediaController.r(mediaExtractor, false);
        int r2 = z ? MediaController.r(mediaExtractor, true) : -1;
        float f2 = j3 / 1000.0f;
        if (r >= 0) {
            mediaExtractor.selectTrack(r);
            MediaFormat trackFormat = mediaExtractor.getTrackFormat(r);
            i = muxer.addTrack(trackFormat, false);
            try {
                i9 = trackFormat.getInteger("max-input-size");
            } catch (Exception e) {
                rk4.g(e, true);
                i9 = 0;
            }
            if (j > 0) {
                mediaExtractor.seekTo(j, 0);
            } else {
                mediaExtractor.seekTo(0L, 0);
            }
            f = 1000.0f;
            i2 = i9;
        } else {
            f = 1000.0f;
            i = -1;
            i2 = 0;
        }
        if (r2 >= 0) {
            mediaExtractor.selectTrack(r2);
            MediaFormat trackFormat2 = mediaExtractor.getTrackFormat(r2);
            if (trackFormat2.getString("mime").equals("audio/unknown")) {
                i3 = -1;
                r2 = -1;
            } else {
                i3 = muxer.addTrack(trackFormat2, true);
                try {
                    i2 = Math.max(trackFormat2.getInteger("max-input-size"), i2);
                } catch (Exception e2) {
                    rk4.g(e2, true);
                }
                if (j > 0) {
                    mediaExtractor.seekTo(j, 0);
                } else {
                    mediaExtractor.seekTo(0L, 0);
                }
            }
        } else {
            i3 = -1;
        }
        if (i2 <= 0) {
            i2 = 65536;
        }
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(i2);
        long j4 = -1;
        if (r2 < 0 && r < 0) {
            return -1L;
        }
        checkConversionCanceled();
        boolean z3 = false;
        long j5 = -1;
        long j6 = 0;
        while (!z3) {
            checkConversionCanceled();
            long j7 = j4;
            if (Build.VERSION.SDK_INT >= 28) {
                long sampleSize = mediaExtractor.getSampleSize();
                i4 = r2;
                if (sampleSize > i2) {
                    int i11 = (int) (sampleSize + 1024);
                    i2 = i11;
                    allocateDirect = ByteBuffer.allocateDirect(i11);
                }
            } else {
                i4 = r2;
            }
            bufferInfo.size = mediaExtractor.readSampleData(allocateDirect, i10);
            int sampleTrackIndex = mediaExtractor.getSampleTrackIndex();
            r2 = i4;
            int i12 = sampleTrackIndex == r ? i : sampleTrackIndex == r2 ? i3 : -1;
            if (i12 != -1) {
                if (sampleTrackIndex != r2 && (array = allocateDirect.array()) != null) {
                    int arrayOffset = allocateDirect.arrayOffset();
                    int limit = allocateDirect.limit() + arrayOffset;
                    int i13 = arrayOffset;
                    int i14 = -1;
                    while (true) {
                        int i15 = limit - 4;
                        if (i13 > i15) {
                            break;
                        }
                        if (array[i13] == 0 && array[i13 + 1] == 0 && array[i13 + 2] == 0) {
                            i7 = i3;
                            i8 = i2;
                        } else {
                            i7 = i3;
                            i8 = i2;
                        }
                        if (i13 != i15) {
                            i13++;
                            i3 = i7;
                            i2 = i8;
                        }
                        if (i14 != -1) {
                            int i16 = (i13 - i14) - (i13 != i15 ? 4 : 0);
                            array[i14] = (byte) (i16 >> 24);
                            array[i14 + 1] = (byte) (i16 >> 16);
                            array[i14 + 2] = (byte) (i16 >> 8);
                            array[i14 + 3] = (byte) i16;
                        }
                        i14 = i13;
                        i13++;
                        i3 = i7;
                        i2 = i8;
                    }
                }
                i5 = i3;
                i6 = i2;
                if (bufferInfo.size >= 0) {
                    bufferInfo.presentationTimeUs = mediaExtractor.getSampleTime();
                    z2 = false;
                } else {
                    bufferInfo.size = 0;
                    z2 = true;
                }
                if (bufferInfo.size > 0 && !z2) {
                    if (sampleTrackIndex == r && j > 0 && j5 == j7) {
                        j5 = bufferInfo.presentationTimeUs;
                    }
                    if (j2 < 0 || bufferInfo.presentationTimeUs < j2) {
                        bufferInfo.offset = 0;
                        bufferInfo.flags = mediaExtractor.getSampleFlags();
                        long writeSampleData = muxer.writeSampleData(i12, allocateDirect, bufferInfo, false);
                        if (writeSampleData != 0 && (s17Var = this.callback) != null) {
                            long j8 = bufferInfo.presentationTimeUs - j5;
                            if (j8 <= j6) {
                                j8 = j6;
                            }
                            ((u90) s17Var).l(writeSampleData, (j8 / f) / f2);
                            j6 = j8;
                        }
                    } else {
                        z2 = true;
                    }
                }
                if (!z2) {
                    mediaExtractor.advance();
                }
            } else {
                i5 = i3;
                i6 = i2;
                if (sampleTrackIndex == -1) {
                    z2 = true;
                } else {
                    mediaExtractor.advance();
                    z2 = false;
                }
            }
            if (z2) {
                z3 = true;
            }
            i3 = i5;
            j4 = j7;
            i2 = i6;
            i10 = 0;
        }
        if (r >= 0) {
            mediaExtractor.unselectTrack(r);
        }
        if (r2 >= 0) {
            mediaExtractor.unselectTrack(r2);
        }
        return j5;
    }

    private static void rethrowWorkerError(DecoderFeeder decoderFeeder, EncoderDrainer encoderDrainer) {
        if (decoderFeeder == null || decoderFeeder.error == null) {
            if (encoderDrainer != null) {
                encoderDrainer.rethrowError();
            }
        } else {
            boolean z = decoderFeeder.error instanceof RuntimeException;
            Throwable th = decoderFeeder.error;
            if (!z) {
                throw new RuntimeException(th);
            }
        }
    }

    private static void setDecoderOperatingRate(MediaFormat mediaFormat) {
        int i = Build.VERSION.SDK_INT;
        if (i < 25) {
            return;
        }
        if (i >= 31 && isSocModel("s5e8835", "SA8155P")) {
            mediaFormat.setInteger("priority", 1);
        }
        mediaFormat.setInteger("operating-rate", 10000);
    }

    private static void setEncoderOperatingRate(MediaFormat mediaFormat) {
        int i = Build.VERSION.SDK_INT;
        if (i < 25) {
            return;
        }
        mediaFormat.setInteger("priority", 1);
        if (i == 26) {
            mediaFormat.setInteger("operating-rate", 30);
        } else if (i < 31 || i > 34 || !isSocModel("SM8550", "SM7450", "SM6450", "SC9863A", "T612", "T606", "T603")) {
            mediaFormat.setInteger("operating-rate", ConnectionsManager.DEFAULT_DATACENTER_ID);
        } else {
            mediaFormat.setInteger("operating-rate", 1000);
        }
    }

    public boolean convertVideo(ConvertVideoParams convertVideoParams) {
        if (convertVideoParams.isSticker) {
            return WebmEncoder.convert(convertVideoParams, 0);
        }
        this.callback = convertVideoParams.callback;
        return convertVideoInternal(convertVideoParams, false, 0);
    }

    public long getLastFrameTimestamp() {
        return this.endPresentationTime;
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class Muxer {
        public final MediaMuxer mediaMuxer;
        public final MP4Builder mp4Builder;
        private long reportedPts;
        private boolean started;

        public Muxer(MP4Builder mP4Builder) {
            this.started = false;
            this.mp4Builder = mP4Builder;
            this.mediaMuxer = null;
        }

        public synchronized int addTrack(MediaFormat mediaFormat, boolean z) {
            MediaMuxer mediaMuxer = this.mediaMuxer;
            if (mediaMuxer != null) {
                return mediaMuxer.addTrack(mediaFormat);
            }
            MP4Builder mP4Builder = this.mp4Builder;
            if (mP4Builder == null) {
                return 0;
            }
            return mP4Builder.addTrack(mediaFormat, z);
        }

        public synchronized void finishMovie() {
            MediaMuxer mediaMuxer = this.mediaMuxer;
            if (mediaMuxer != null) {
                mediaMuxer.stop();
                this.mediaMuxer.release();
            } else {
                MP4Builder mP4Builder = this.mp4Builder;
                if (mP4Builder != null) {
                    mP4Builder.finishMovie();
                }
            }
        }

        public synchronized long getLastFrameTimestamp(int i, MediaCodec.BufferInfo bufferInfo) {
            if (this.mediaMuxer != null) {
                return bufferInfo.presentationTimeUs;
            }
            MP4Builder mP4Builder = this.mp4Builder;
            if (mP4Builder == null) {
                return 0L;
            }
            return mP4Builder.getLastFrameTimestamp(i);
        }

        public void start() {
            MediaMuxer mediaMuxer = this.mediaMuxer;
            if (mediaMuxer != null) {
                mediaMuxer.start();
            }
        }

        public synchronized void writeSampleAndReport(int i, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo, boolean z, long j, s17 s17Var, float f) {
            long writeSampleData = writeSampleData(i, byteBuffer, bufferInfo, z);
            long j2 = this.reportedPts;
            if (j > j2) {
                this.reportedPts = j;
            } else {
                j = j2;
            }
            if (writeSampleData != 0 && s17Var != null) {
                ((u90) s17Var).l(writeSampleData, (j / 1000.0f) / f);
            }
        }

        public synchronized long writeSampleData(int i, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo, boolean z) {
            MediaMuxer mediaMuxer = this.mediaMuxer;
            if (mediaMuxer != null) {
                if (!this.started) {
                    mediaMuxer.start();
                    this.started = true;
                }
                this.mediaMuxer.writeSampleData(i, byteBuffer, bufferInfo);
                return 0L;
            }
            MP4Builder mP4Builder = this.mp4Builder;
            if (mP4Builder == null) {
                return 0L;
            }
            return mP4Builder.writeSampleData(i, byteBuffer, bufferInfo, z);
        }

        public Muxer(MediaMuxer mediaMuxer) {
            this.started = false;
            this.mp4Builder = null;
            this.mediaMuxer = mediaMuxer;
        }
    }
}
