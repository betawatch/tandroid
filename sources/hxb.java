// default package

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.net.Uri;
import android.view.Surface;
import android.view.TextureView;
import android.view.ViewPropertyAnimator;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.video.VideoFramesRewinder;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.VoIPFeedbackActivity;
import org.webrtc.VideoFileRenderer;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final /* synthetic */ class hxb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hxb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        boolean z;
        String str;
        as2 as2Var = (as2) this.b;
        synchronized (((AtomicMarkableReference) as2Var.h)) {
            z = false;
            if (((AtomicMarkableReference) as2Var.h).isMarked()) {
                str = (String) ((AtomicMarkableReference) as2Var.h).getReference();
                ((AtomicMarkableReference) as2Var.h).set(str, false);
                z = true;
            } else {
                str = null;
            }
        }
        if (z) {
            ((cj7) as2Var.a).i((String) as2Var.c, str);
        }
    }

    private final void b() {
        wj4 wj4Var = (wj4) this.b;
        Map map = null;
        ((AtomicReference) wj4Var.c).set(null);
        synchronized (wj4Var) {
            if (((AtomicMarkableReference) wj4Var.b).isMarked()) {
                map = ((w06) ((AtomicMarkableReference) wj4Var.b).getReference()).a();
                AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) wj4Var.b;
                atomicMarkableReference.set((w06) atomicMarkableReference.getReference(), false);
            }
        }
        if (map != null) {
            as2 as2Var = (as2) wj4Var.d;
            ((cj7) as2Var.a).h((String) as2Var.c, map, wj4Var.a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:195:0x0395 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:200:0x03b3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:219:0x03a2 A[SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        int i;
        boolean z2;
        long j;
        MediaCodec.BufferInfo bufferInfo;
        int i2;
        short s;
        boolean z3;
        int i3 = 8;
        boolean z4 = true;
        switch (this.a) {
            case 0:
                ixb ixbVar = (ixb) this.b;
                try {
                    int round = Math.round(((ixbVar.h * ixbVar.g.getInteger("sample-rate")) / ixbVar.b) / 5.0f);
                    MediaCodec createDecoderByType = MediaCodec.createDecoderByType(ixbVar.g.getString("mime"));
                    if (createDecoderByType != null) {
                        createDecoderByType.configure(ixbVar.g, (Surface) null, (MediaCrypto) null, 0);
                        createDecoderByType.start();
                        createDecoderByType.getInputBuffers();
                        createDecoderByType.getOutputBuffers();
                        short[] sArr = new short[32];
                        int i4 = -1;
                        int i5 = -1;
                        boolean z5 = false;
                        int i6 = 0;
                        int i7 = 0;
                        int i8 = 0;
                        short s2 = 0;
                        while (true) {
                            MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
                            int dequeueInputBuffer = createDecoderByType.dequeueInputBuffer(2500L);
                            if (dequeueInputBuffer >= 0) {
                                int readSampleData = ixbVar.f.readSampleData(createDecoderByType.getInputBuffer(dequeueInputBuffer), 0);
                                if (readSampleData < 0) {
                                    z = z4;
                                    j = 2500;
                                    try {
                                        createDecoderByType.queueInputBuffer(dequeueInputBuffer, 0, 0, 0L, 4);
                                        i = i3;
                                        z2 = z;
                                        bufferInfo = bufferInfo2;
                                    } catch (Exception e) {
                                        e = e;
                                        zd4.g(e, z);
                                        return;
                                    }
                                } else {
                                    z = z4;
                                    z2 = z5;
                                    j = 2500;
                                    i = i3;
                                    bufferInfo = bufferInfo2;
                                    createDecoderByType.queueInputBuffer(dequeueInputBuffer, 0, readSampleData, ixbVar.f.getSampleTime(), 0);
                                    ixbVar.f.advance();
                                }
                            } else {
                                i = i3;
                                z = z4;
                                z2 = z5;
                                j = 2500;
                                bufferInfo = bufferInfo2;
                            }
                            if (i5 >= 0) {
                                createDecoderByType.getOutputBuffer(i5).position(0);
                            }
                            i5 = createDecoderByType.dequeueOutputBuffer(bufferInfo, j);
                            while (i5 != i4 && !z2) {
                                if (i5 >= 0) {
                                    ByteBuffer outputBuffer = createDecoderByType.getOutputBuffer(i5);
                                    if (outputBuffer != null && bufferInfo.size > 0) {
                                        int i9 = i8;
                                        while (true) {
                                            if (outputBuffer.remaining() > 0) {
                                                short s3 = (short) (((outputBuffer.get() & 255) << 8) | (outputBuffer.get() & 255));
                                                if (i9 >= round) {
                                                    sArr[i6 - i7] = s2;
                                                    int i10 = i6 + 1;
                                                    int i11 = i10 - i7;
                                                    if (i11 >= sArr.length || i10 >= ixbVar.b) {
                                                        short[] sArr2 = new short[sArr.length];
                                                        gl.d3(new z39((Object) ixbVar, (Object) sArr, i11, (byte) 27));
                                                        i7 = i10;
                                                        sArr = sArr2;
                                                    }
                                                    if (i10 >= ixbVar.d.length) {
                                                        i8 = 0;
                                                        s2 = 0;
                                                        i6 = i10;
                                                    } else {
                                                        s = 0;
                                                        i6 = i10;
                                                        i9 = 0;
                                                    }
                                                } else {
                                                    s = s2;
                                                }
                                                s2 = s < s3 ? s3 : s;
                                                i9++;
                                                i2 = i;
                                                if (outputBuffer.remaining() >= i2) {
                                                    outputBuffer.position(outputBuffer.position() + i2);
                                                    i = i2;
                                                }
                                            } else {
                                                i2 = i;
                                            }
                                        }
                                        i8 = i9;
                                        createDecoderByType.releaseOutputBuffer(i5, false);
                                        if ((bufferInfo.flags & 4) == 0) {
                                            z5 = z;
                                            int i12 = i6;
                                            synchronized (ixbVar.i) {
                                                if (!ixbVar.j) {
                                                    if (!z5 && i12 < ixbVar.b) {
                                                        i6 = i12;
                                                        i3 = i2;
                                                        z4 = z;
                                                        i4 = -1;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i2 = i;
                                    createDecoderByType.releaseOutputBuffer(i5, false);
                                    if ((bufferInfo.flags & 4) == 0) {
                                    }
                                } else {
                                    i2 = i;
                                    if (i5 == -3) {
                                        createDecoderByType.getOutputBuffers();
                                    }
                                }
                                i5 = createDecoderByType.dequeueOutputBuffer(bufferInfo, j);
                                i = i2;
                                i4 = -1;
                            }
                            i2 = i;
                            z5 = z2;
                            int i122 = i6;
                            synchronized (ixbVar.i) {
                            }
                        }
                        createDecoderByType.stop();
                        createDecoderByType.release();
                        ixbVar.f.release();
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    e = e2;
                    z = z4;
                }
                break;
            case 1:
                kxb kxbVar = (kxb) this.b;
                nxb nxbVar = kxbVar.c;
                if (nxbVar != null) {
                    long j2 = nxbVar.a;
                    if (j2 > 0) {
                        kxbVar.e = j2;
                        kxbVar.l.q();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                ((nxb) this.b).c();
                return;
            case 3:
                r2c r2cVar = (r2c) this.b;
                ViewPropertyAnimator duration = r2cVar.animate().alpha(0.0f).setListener(new reb(r2cVar, (byte) 5)).setDuration(300L);
                r2cVar.b = duration;
                duration.start();
                return;
            case 4:
                h3c h3cVar = (h3c) this.b;
                vhc vhcVar = h3cVar.b;
                if (vhcVar != null) {
                    vhcVar.a(Long.valueOf(h3cVar.a.t));
                    return;
                }
                return;
            case 5:
                ((b4c) this.b).J.r.f();
                return;
            case 6:
                ((j4c) this.b).b.D0();
                return;
            case 7:
                q6c q6cVar = (q6c) ((d6a) this.b).c;
                if (q6cVar.i()) {
                    q6cVar.j();
                    return;
                }
                return;
            case 8:
                ((q7c) this.b).i();
                return;
            case 9:
                ((f9c) this.b).c.setVisibility(8);
                return;
            case 10:
                ((ns1) this.b).c.presentFragment(new zi9());
                return;
            case 11:
                gac gacVar = (gac) this.b;
                fg7 fg7Var = gacVar.n;
                String string = fg7Var.Y3.getString("translating_dialog_languages2", null);
                if (string != null) {
                    for (String str : string.split(";")) {
                        String[] split = str.split("=");
                        if (split.length >= 2) {
                            long parseLong = Long.parseLong(split[0]);
                            String[] split2 = split[1].split(">");
                            if (split2.length == 2) {
                                String str2 = split2[0];
                                String str3 = split2[1];
                                if (str3.length() <= 0 || str3.charAt(str3.length() - 1) != '!') {
                                    z3 = false;
                                } else {
                                    str3 = et2.m(1, 0, str3);
                                    z3 = true;
                                }
                                if ("null".equals(str2)) {
                                    str2 = null;
                                }
                                if ("null".equals(str3)) {
                                    str3 = null;
                                }
                                if (str2 != null) {
                                    gacVar.e.put(Long.valueOf(parseLong), str2);
                                    if (!gacVar.v(str2)) {
                                        gacVar.a.put(parseLong, Boolean.valueOf(!z3));
                                        gacVar.b.add(Long.valueOf(parseLong));
                                    }
                                    if (str3 != null) {
                                        gacVar.d.put(Long.valueOf(parseLong), str3);
                                    }
                                }
                            }
                        }
                    }
                    Set<String> stringSet = fg7Var.Y3.getStringSet("hidden_translation_at", null);
                    if (stringSet != null) {
                        Iterator<String> it = stringSet.iterator();
                        while (it.hasNext()) {
                            try {
                                gacVar.h.add(Long.valueOf(Long.parseLong(it.next())));
                            } catch (Exception e3) {
                                zd4.g(e3, true);
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            case 12:
                ((tac) this.b).requestLayout();
                return;
            case 13:
                ((fdc) this.b).f();
                return;
            case 14:
                fec fecVar = ((gec) this.b).a;
                if (fecVar != null) {
                    fecVar.i();
                    return;
                }
                return;
            case 15:
                UndoView undoView = (UndoView) this.b;
                int i13 = UndoView.j0;
                try {
                    undoView.f.performHapticFeedback(3, 2);
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 16:
                ((kfc) this.b).invalidateSelf();
                return;
            case 17:
                a();
                return;
            case 18:
                b();
                return;
            case 19:
                qh4 qh4Var = ((rjc) this.b).b;
                if (qh4Var != null) {
                    qh4Var.b(false, true, false);
                    return;
                }
                return;
            case 20:
                ((VideoFileRenderer) this.b).lambda$release$3();
                return;
            case 21:
                ((fkc) this.b).c();
                return;
            case 22:
                ((VideoFramesRewinder) this.b).lambda$new$2();
                return;
            case 23:
                rkc rkcVar = (rkc) this.b;
                y74 y74Var = rkcVar.d;
                if (y74Var != null) {
                    TextureView textureView = rkcVar.n;
                    y74Var.y1();
                    if (textureView != null && textureView == y74Var.X) {
                        y74Var.y1();
                        y74Var.i1();
                        y74Var.q1(null);
                        y74Var.f1(0, 0);
                    }
                    rkcVar.d.s1(rkcVar.n);
                    ArrayList arrayList = rkcVar.O;
                    if (arrayList != null) {
                        rkcVar.j0(arrayList, rkcVar.P);
                    } else {
                        boolean z6 = rkcVar.W;
                        Uri uri = rkcVar.S;
                        String str4 = rkcVar.U;
                        if (z6) {
                            rkcVar.k0(uri, str4, rkcVar.T, rkcVar.V);
                        } else {
                            rkcVar.i0(uri, str4);
                        }
                    }
                    rkcVar.g0();
                    return;
                }
                return;
            case 24:
                rkc rkcVar2 = (rkc) ((fr9) this.b).f;
                rkcVar2.c0.removeCallbacksAndMessages(null);
                rkcVar2.L.s(false, null);
                return;
            case 25:
                ((zkc) this.b).g = false;
                return;
            case 26:
                ((flc) this.b).a();
                return;
            case 27:
                jlc jlcVar = (jlc) this.b;
                jlcVar.h = 0.0f;
                km kmVar = jlcVar.b;
                if (kmVar != null) {
                    kmVar.u();
                    jlcVar.b = null;
                    return;
                }
                return;
            case 28:
                ((ooc) this.b).c();
                return;
            default:
                ((VoIPFeedbackActivity) this.b).finish();
                return;
        }
    }
}
