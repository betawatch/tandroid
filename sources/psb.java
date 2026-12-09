// default package

import android.graphics.drawable.Drawable;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.view.Surface;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class psb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ psb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        boolean z;
        String str;
        xs2 xs2Var = (xs2) this.b;
        synchronized (((AtomicMarkableReference) xs2Var.h)) {
            z = false;
            if (((AtomicMarkableReference) xs2Var.h).isMarked()) {
                str = (String) ((AtomicMarkableReference) xs2Var.h).getReference();
                ((AtomicMarkableReference) xs2Var.h).set(str, false);
                z = true;
            } else {
                str = null;
            }
        }
        if (z) {
            ((tl7) xs2Var.a).i((String) xs2Var.c, str);
        }
    }

    private final void b() {
        hl4 hl4Var = (hl4) this.b;
        Map map = null;
        ((AtomicReference) hl4Var.c).set(null);
        synchronized (hl4Var) {
            if (((AtomicMarkableReference) hl4Var.b).isMarked()) {
                map = ((l36) ((AtomicMarkableReference) hl4Var.b).getReference()).a();
                AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) hl4Var.b;
                atomicMarkableReference.set((l36) atomicMarkableReference.getReference(), false);
            }
        }
        if (map != null) {
            xs2 xs2Var = (xs2) hl4Var.d;
            ((tl7) xs2Var.a).h((String) xs2Var.c, map, hl4Var.a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:168:0x030d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        boolean z2;
        int i;
        boolean z3;
        long j;
        MediaCodec.BufferInfo bufferInfo;
        short s;
        boolean z4;
        int i2 = -1;
        int i3 = 8;
        boolean z5 = true;
        int i4 = 0;
        switch (this.a) {
            case 0:
                dv7.f(((qsb) this.b).g.c).k(dv7.i2, 0);
                return;
            case 1:
                bm.H3(((gub) this.b).s0);
                return;
            case 2:
                bvb bvbVar = (bvb) this.b;
                bvbVar.C.invalidate();
                bvbVar.R();
                return;
            case 3:
                ((bvb) ((gw3) this.b).c).R();
                return;
            case 4:
                ((dvb) this.b).a();
                return;
            case 5:
                ovb ovbVar = (ovb) this.b;
                ovbVar.P = true;
                ovbVar.M.onFirstFrameRendered();
                return;
            case 6:
                ArrayList arrayList = ((svb) this.b).a;
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    ((View) arrayList.get(i5)).setVisibility(8);
                    if (arrayList.get(i5) instanceof vd2) {
                        ((vd2) arrayList.get(i5)).j3(false, false);
                        ((vd2) arrayList.get(i5)).l3(false, false, false);
                    }
                }
                return;
            case 7:
                Drawable drawable = (Drawable) this.b;
                nwb.d = null;
                nwb.O();
                if (!nwb.b) {
                    nwb.i(drawable);
                    nwb.g(drawable);
                }
                dv7.e().k(dv7.E4, new Object[0]);
                return;
            case 8:
                gzb gzbVar = (gzb) this.b;
                gzbVar.y = -1;
                while (true) {
                    vd2[] vd2VarArr = gzbVar.n;
                    if (i4 >= vd2VarArr.length) {
                        return;
                    }
                    vd2 vd2Var = vd2VarArr[i4];
                    if (vd2Var != null) {
                        vd2Var.invalidate();
                    }
                    i4++;
                }
            case 9:
                ozb ozbVar = (ozb) this.b;
                ozbVar.K = null;
                ozbVar.I.animate().scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(t63.f).start();
                return;
            case 10:
                r0c r0cVar = (r0c) this.b;
                try {
                    int round = Math.round(((r0cVar.h * r0cVar.g.getInteger("sample-rate")) / r0cVar.b) / 5.0f);
                    MediaCodec createDecoderByType = MediaCodec.createDecoderByType(r0cVar.g.getString("mime"));
                    if (createDecoderByType != null) {
                        createDecoderByType.configure(r0cVar.g, (Surface) null, (MediaCrypto) null, 0);
                        createDecoderByType.start();
                        createDecoderByType.getInputBuffers();
                        createDecoderByType.getOutputBuffers();
                        short[] sArr = new short[32];
                        int i6 = -1;
                        boolean z6 = false;
                        int i7 = 0;
                        int i8 = 0;
                        int i9 = 0;
                        short s2 = 0;
                        while (true) {
                            MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
                            int dequeueInputBuffer = createDecoderByType.dequeueInputBuffer(2500L);
                            if (dequeueInputBuffer >= 0) {
                                int readSampleData = r0cVar.f.readSampleData(createDecoderByType.getInputBuffer(dequeueInputBuffer), 0);
                                if (readSampleData < 0) {
                                    i = i3;
                                    j = 2500;
                                    try {
                                        createDecoderByType.queueInputBuffer(dequeueInputBuffer, 0, 0, 0L, 4);
                                        z3 = z5;
                                        z = z3;
                                        bufferInfo = bufferInfo2;
                                    } catch (Exception e) {
                                        e = e;
                                        z2 = z5;
                                        mf4.g(e, z2);
                                        return;
                                    }
                                } else {
                                    i = i3;
                                    z3 = z6;
                                    j = 2500;
                                    z = z5;
                                    bufferInfo = bufferInfo2;
                                    createDecoderByType.queueInputBuffer(dequeueInputBuffer, 0, readSampleData, r0cVar.f.getSampleTime(), 0);
                                    r0cVar.f.advance();
                                }
                            } else {
                                i = i3;
                                z3 = z6;
                                z = z5;
                                j = 2500;
                                bufferInfo = bufferInfo2;
                            }
                            if (i6 >= 0) {
                                try {
                                    createDecoderByType.getOutputBuffer(i6).position(0);
                                } catch (Exception e2) {
                                    e = e2;
                                    z2 = z;
                                    mf4.g(e, z2);
                                    return;
                                }
                            }
                            i6 = createDecoderByType.dequeueOutputBuffer(bufferInfo, j);
                            while (i6 != i2 && !z3) {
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
                                                if (i12 >= sArr.length || i11 >= r0cVar.b) {
                                                    short[] sArr2 = new short[sArr.length];
                                                    bm.f3(new qz8((Object) r0cVar, (Object) sArr, i12, (byte) 29));
                                                    i8 = i11;
                                                    sArr = sArr2;
                                                }
                                                if (i11 >= r0cVar.d.length) {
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
                                        z6 = z;
                                        int i14 = i7;
                                        synchronized (r0cVar.i) {
                                            if (!r0cVar.j) {
                                                if (!z6 && i14 < r0cVar.b) {
                                                    i7 = i14;
                                                    z5 = z;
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
                            z6 = z3;
                            int i142 = i7;
                            synchronized (r0cVar.i) {
                            }
                        }
                        createDecoderByType.stop();
                        createDecoderByType.release();
                        r0cVar.f.release();
                        return;
                    }
                    return;
                } catch (Exception e3) {
                    e = e3;
                    z = z5;
                }
                break;
            case 11:
                t0c t0cVar = (t0c) this.b;
                w0c w0cVar = t0cVar.c;
                if (w0cVar != null) {
                    long j2 = w0cVar.a;
                    if (j2 > 0) {
                        t0cVar.e = j2;
                        t0cVar.l.q();
                        return;
                    }
                    return;
                }
                return;
            case 12:
                ((w0c) this.b).c();
                return;
            case 13:
                z5c z5cVar = (z5c) this.b;
                ViewPropertyAnimator duration = z5cVar.animate().alpha(0.0f).setListener(new tcb(z5cVar, (byte) 11)).setDuration(300L);
                z5cVar.b = duration;
                duration.start();
                return;
            case 14:
                p6c p6cVar = (p6c) this.b;
                glc glcVar = p6cVar.b;
                if (glcVar != null) {
                    glcVar.a(Long.valueOf(p6cVar.a.t));
                    return;
                }
                return;
            case 15:
                ((j7c) this.b).J.r.f();
                return;
            case 16:
                ((r7c) this.b).b.D0();
                return;
            case 17:
                x9c x9cVar = (x9c) ((h9a) this.b).c;
                if (x9cVar.i()) {
                    x9cVar.j();
                    return;
                }
                return;
            case 18:
                ((xac) this.b).i();
                return;
            case 19:
                ((mcc) this.b).c.setVisibility(8);
                return;
            case 20:
                ((lt1) this.b).c.presentFragment(new am9());
                return;
            case 21:
                ndc ndcVar = (ndc) this.b;
                xi7 xi7Var = ndcVar.n;
                String string = xi7Var.a4.getString("translating_dialog_languages2", null);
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
                                    z4 = false;
                                } else {
                                    str3 = lu2.m(1, 0, str3);
                                    z4 = true;
                                }
                                if ("null".equals(str2)) {
                                    str2 = null;
                                }
                                if ("null".equals(str3)) {
                                    str3 = null;
                                }
                                if (str2 != null) {
                                    ndcVar.e.put(Long.valueOf(parseLong), str2);
                                    if (!ndcVar.w(str2)) {
                                        ndcVar.a.put(parseLong, Boolean.valueOf(!z4));
                                        ndcVar.b.add(Long.valueOf(parseLong));
                                    }
                                    if (str3 != null) {
                                        ndcVar.d.put(Long.valueOf(parseLong), str3);
                                    }
                                }
                            }
                        }
                    }
                    Set<String> stringSet = xi7Var.a4.getStringSet("hidden_translation_at", null);
                    if (stringSet != null) {
                        Iterator<String> it = stringSet.iterator();
                        while (it.hasNext()) {
                            try {
                                ndcVar.h.add(Long.valueOf(Long.parseLong(it.next())));
                            } catch (Exception e4) {
                                mf4.g(e4, true);
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            case 22:
                ((aec) this.b).requestLayout();
                return;
            case 23:
                ((qgc) this.b).f();
                return;
            case 24:
                qhc qhcVar = ((rhc) this.b).a;
                if (qhcVar != null) {
                    qhcVar.h();
                    return;
                }
                return;
            case 25:
                UndoView undoView = (UndoView) this.b;
                int i15 = UndoView.j0;
                try {
                    undoView.f.performHapticFeedback(3, 2);
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 26:
                ((vic) this.b).invalidateSelf();
                return;
            case 27:
                a();
                return;
            case 28:
                b();
                return;
            default:
                dj4 dj4Var = ((cnc) this.b).b;
                if (dj4Var != null) {
                    dj4Var.b(false, true, false);
                    return;
                }
                return;
        }
    }
}
