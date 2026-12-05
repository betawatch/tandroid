// default package

import android.graphics.drawable.Drawable;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.net.Uri;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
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
import org.webrtc.VideoFileRenderer;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pub implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ pub(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        boolean z;
        String str;
        os2 os2Var = (os2) this.b;
        synchronized (((AtomicMarkableReference) os2Var.h)) {
            z = false;
            if (((AtomicMarkableReference) os2Var.h).isMarked()) {
                str = (String) ((AtomicMarkableReference) os2Var.h).getReference();
                ((AtomicMarkableReference) os2Var.h).set(str, false);
                z = true;
            } else {
                str = null;
            }
        }
        if (z) {
            ((hk7) os2Var.a).i((String) os2Var.c, str);
        }
    }

    private final void b() {
        bl4 bl4Var = (bl4) this.b;
        Map map = null;
        ((AtomicReference) bl4Var.c).set(null);
        synchronized (bl4Var) {
            if (((AtomicMarkableReference) bl4Var.b).isMarked()) {
                map = ((b26) ((AtomicMarkableReference) bl4Var.b).getReference()).a();
                AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) bl4Var.b;
                atomicMarkableReference.set((b26) atomicMarkableReference.getReference(), false);
            }
        }
        if (map != null) {
            os2 os2Var = (os2) bl4Var.d;
            ((hk7) os2Var.a).h((String) os2Var.c, map, bl4Var.a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:195:0x0382 A[EXC_TOP_SPLITTER, SYNTHETIC] */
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
        short s;
        boolean z3;
        int i2 = -1;
        int i3 = 8;
        boolean z4 = true;
        int i4 = 0;
        switch (this.a) {
            case 0:
                ArrayList arrayList = ((qub) this.b).a;
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    ((View) arrayList.get(i5)).setVisibility(8);
                    if (arrayList.get(i5) instanceof ld2) {
                        ((ld2) arrayList.get(i5)).m3(false, false);
                        ((ld2) arrayList.get(i5)).o3(false, false, false);
                    }
                }
                return;
            case 1:
                Drawable drawable = (Drawable) this.b;
                lvb.d = null;
                lvb.O();
                if (!lvb.b) {
                    lvb.i(drawable);
                    lvb.g(drawable);
                }
                rt7.e().k(rt7.E4, new Object[0]);
                return;
            case 2:
                fyb fybVar = (fyb) this.b;
                fybVar.y = -1;
                while (true) {
                    ld2[] ld2VarArr = fybVar.n;
                    if (i4 >= ld2VarArr.length) {
                        return;
                    }
                    ld2 ld2Var = ld2VarArr[i4];
                    if (ld2Var != null) {
                        ld2Var.invalidate();
                    }
                    i4++;
                }
            case 3:
                nyb nybVar = (nyb) this.b;
                nybVar.K = null;
                nybVar.I.animate().scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(j63.f).start();
                return;
            case 4:
                qzb qzbVar = (qzb) this.b;
                try {
                    int round = Math.round(((qzbVar.h * qzbVar.g.getInteger("sample-rate")) / qzbVar.b) / 5.0f);
                    MediaCodec createDecoderByType = MediaCodec.createDecoderByType(qzbVar.g.getString("mime"));
                    if (createDecoderByType != null) {
                        createDecoderByType.configure(qzbVar.g, (Surface) null, (MediaCrypto) null, 0);
                        createDecoderByType.start();
                        createDecoderByType.getInputBuffers();
                        createDecoderByType.getOutputBuffers();
                        short[] sArr = new short[32];
                        int i6 = -1;
                        boolean z5 = false;
                        int i7 = 0;
                        int i8 = 0;
                        int i9 = 0;
                        short s2 = 0;
                        while (true) {
                            MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
                            int dequeueInputBuffer = createDecoderByType.dequeueInputBuffer(2500L);
                            if (dequeueInputBuffer >= 0) {
                                int readSampleData = qzbVar.f.readSampleData(createDecoderByType.getInputBuffer(dequeueInputBuffer), 0);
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
                                        ef4.g(e, z);
                                        return;
                                    }
                                } else {
                                    z = z4;
                                    z2 = z5;
                                    j = 2500;
                                    i = i3;
                                    bufferInfo = bufferInfo2;
                                    createDecoderByType.queueInputBuffer(dequeueInputBuffer, 0, readSampleData, qzbVar.f.getSampleTime(), 0);
                                    qzbVar.f.advance();
                                }
                            } else {
                                i = i3;
                                z = z4;
                                z2 = z5;
                                j = 2500;
                                bufferInfo = bufferInfo2;
                            }
                            if (i6 >= 0) {
                                createDecoderByType.getOutputBuffer(i6).position(0);
                            }
                            i6 = createDecoderByType.dequeueOutputBuffer(bufferInfo, j);
                            while (i6 != i2 && !z2) {
                                if (i6 >= 0) {
                                    ByteBuffer outputBuffer = createDecoderByType.getOutputBuffer(i6);
                                    if (outputBuffer != null && bufferInfo.size > 0) {
                                        int i10 = i9;
                                        while (outputBuffer.remaining() > 0) {
                                            short s3 = (short) (((outputBuffer.get() & 255) << 8) | (outputBuffer.get() & 255));
                                            if (i10 >= round) {
                                                sArr[i7 - i8] = s2;
                                                int i11 = i7 + 1;
                                                int i12 = i11 - i8;
                                                if (i12 >= sArr.length || i11 >= qzbVar.b) {
                                                    short[] sArr2 = new short[sArr.length];
                                                    pl.e3(new a69((Object) qzbVar, (Object) sArr, i12, (byte) 27));
                                                    i8 = i11;
                                                    sArr = sArr2;
                                                }
                                                if (i11 >= qzbVar.d.length) {
                                                    i9 = 0;
                                                    s2 = 0;
                                                    i7 = i11;
                                                } else {
                                                    s = 0;
                                                    i7 = i11;
                                                    i10 = 0;
                                                }
                                            } else {
                                                s = s2;
                                            }
                                            s2 = s < s3 ? s3 : s;
                                            i10++;
                                            int i13 = i;
                                            if (outputBuffer.remaining() >= i13) {
                                                outputBuffer.position(outputBuffer.position() + i13);
                                                i = 8;
                                            } else {
                                                i9 = i10;
                                            }
                                        }
                                        i9 = i10;
                                    }
                                    createDecoderByType.releaseOutputBuffer(i6, false);
                                    if ((bufferInfo.flags & 4) != 0) {
                                        z5 = z;
                                        int i14 = i7;
                                        synchronized (qzbVar.i) {
                                            if (!qzbVar.j) {
                                                if (!z5 && i14 < qzbVar.b) {
                                                    i7 = i14;
                                                    z4 = z;
                                                    i2 = -1;
                                                    i3 = 8;
                                                }
                                            }
                                        }
                                    }
                                } else if (i6 == -3) {
                                    createDecoderByType.getOutputBuffers();
                                }
                                i6 = createDecoderByType.dequeueOutputBuffer(bufferInfo, j);
                                i2 = -1;
                                i = 8;
                            }
                            z5 = z2;
                            int i142 = i7;
                            synchronized (qzbVar.i) {
                            }
                        }
                        createDecoderByType.stop();
                        createDecoderByType.release();
                        qzbVar.f.release();
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    e = e2;
                    z = z4;
                }
                break;
            case 5:
                szb szbVar = (szb) this.b;
                vzb vzbVar = szbVar.c;
                if (vzbVar != null) {
                    long j2 = vzbVar.a;
                    if (j2 > 0) {
                        szbVar.e = j2;
                        szbVar.l.q();
                        return;
                    }
                    return;
                }
                return;
            case 6:
                ((vzb) this.b).c();
                return;
            case 7:
                y4c y4cVar = (y4c) this.b;
                ViewPropertyAnimator duration = y4cVar.animate().alpha(0.0f).setListener(new kcb(y4cVar, (byte) 9)).setDuration(300L);
                y4cVar.b = duration;
                duration.start();
                return;
            case 8:
                o5c o5cVar = (o5c) this.b;
                fkc fkcVar = o5cVar.b;
                if (fkcVar != null) {
                    fkcVar.a(Long.valueOf(o5cVar.a.t));
                    return;
                }
                return;
            case 9:
                ((i6c) this.b).J.r.f();
                return;
            case 10:
                ((q6c) this.b).b.D0();
                return;
            case 11:
                x8c x8cVar = (x8c) ((b8a) this.b).c;
                if (x8cVar.i()) {
                    x8cVar.j();
                    return;
                }
                return;
            case 12:
                ((x9c) this.b).i();
                return;
            case 13:
                ((mbc) this.b).c.setVisibility(8);
                return;
            case 14:
                ((at1) this.b).c.presentFragment(new vk9());
                return;
            case 15:
                ncc nccVar = (ncc) this.b;
                kh7 kh7Var = nccVar.n;
                String string = kh7Var.a4.getString("translating_dialog_languages2", null);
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
                                    str3 = zt2.m(1, 0, str3);
                                    z3 = true;
                                }
                                if ("null".equals(str2)) {
                                    str2 = null;
                                }
                                if ("null".equals(str3)) {
                                    str3 = null;
                                }
                                if (str2 != null) {
                                    nccVar.e.put(Long.valueOf(parseLong), str2);
                                    if (!nccVar.w(str2)) {
                                        nccVar.a.put(parseLong, Boolean.valueOf(!z3));
                                        nccVar.b.add(Long.valueOf(parseLong));
                                    }
                                    if (str3 != null) {
                                        nccVar.d.put(Long.valueOf(parseLong), str3);
                                    }
                                }
                            }
                        }
                    }
                    Set<String> stringSet = kh7Var.a4.getStringSet("hidden_translation_at", null);
                    if (stringSet != null) {
                        Iterator<String> it = stringSet.iterator();
                        while (it.hasNext()) {
                            try {
                                nccVar.h.add(Long.valueOf(Long.parseLong(it.next())));
                            } catch (Exception e3) {
                                ef4.g(e3, true);
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            case 16:
                ((bdc) this.b).requestLayout();
                return;
            case 17:
                ((pfc) this.b).f();
                return;
            case 18:
                pgc pgcVar = ((qgc) this.b).a;
                if (pgcVar != null) {
                    pgcVar.k();
                    return;
                }
                return;
            case 19:
                UndoView undoView = (UndoView) this.b;
                int i15 = UndoView.j0;
                try {
                    undoView.f.performHapticFeedback(3, 2);
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 20:
                ((uhc) this.b).invalidateSelf();
                return;
            case 21:
                a();
                return;
            case 22:
                b();
                return;
            case 23:
                vi4 vi4Var = ((amc) this.b).b;
                if (vi4Var != null) {
                    vi4Var.b(false, true, false);
                    return;
                }
                return;
            case 24:
                ((VideoFileRenderer) this.b).lambda$release$3();
                return;
            case 25:
                ((omc) this.b).c();
                return;
            case 26:
                ((VideoFramesRewinder) this.b).lambda$new$2();
                return;
            case 27:
                bnc bncVar = (bnc) this.b;
                t84 t84Var = bncVar.d;
                if (t84Var != null) {
                    TextureView textureView = bncVar.n;
                    t84Var.y1();
                    if (textureView != null && textureView == t84Var.X) {
                        t84Var.y1();
                        t84Var.i1();
                        t84Var.q1(null);
                        t84Var.f1(0, 0);
                    }
                    bncVar.d.s1(bncVar.n);
                    ArrayList arrayList2 = bncVar.O;
                    if (arrayList2 != null) {
                        bncVar.j0(arrayList2, bncVar.P);
                    } else {
                        boolean z6 = bncVar.W;
                        Uri uri = bncVar.S;
                        String str4 = bncVar.U;
                        if (z6) {
                            bncVar.k0(uri, str4, bncVar.T, bncVar.V);
                        } else {
                            bncVar.i0(uri, str4);
                        }
                    }
                    bncVar.g0();
                    return;
                }
                return;
            case 28:
                bnc bncVar2 = (bnc) ((at9) this.b).f;
                bncVar2.c0.removeCallbacksAndMessages(null);
                bncVar2.L.v(false, null);
                return;
            default:
                ((jnc) this.b).g = false;
                return;
        }
    }
}
