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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eyb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ eyb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        boolean z;
        String str;
        eh4 eh4Var = (eh4) this.b;
        synchronized (((AtomicMarkableReference) eh4Var.h)) {
            z = false;
            if (((AtomicMarkableReference) eh4Var.h).isMarked()) {
                str = (String) ((AtomicMarkableReference) eh4Var.h).getReference();
                ((AtomicMarkableReference) eh4Var.h).set(str, false);
                z = true;
            } else {
                str = null;
            }
        }
        if (z) {
            ((ln7) eh4Var.b).i((String) eh4Var.a, str);
        }
    }

    private final void b() {
        sl4 sl4Var = (sl4) this.b;
        Map map = null;
        ((AtomicReference) sl4Var.c).set(null);
        synchronized (sl4Var) {
            if (((AtomicMarkableReference) sl4Var.b).isMarked()) {
                map = ((v46) ((AtomicMarkableReference) sl4Var.b).getReference()).a();
                AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) sl4Var.b;
                atomicMarkableReference.set((v46) atomicMarkableReference.getReference(), false);
            }
        }
        if (map != null) {
            eh4 eh4Var = (eh4) sl4Var.d;
            ((ln7) eh4Var.b).h((String) eh4Var.a, map, sl4Var.a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:168:0x030f A[EXC_TOP_SPLITTER, SYNTHETIC] */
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
                bm.I3(((hyb) this.b).s0);
                return;
            case 1:
                czb czbVar = (czb) this.b;
                czbVar.C.invalidate();
                czbVar.R();
                return;
            case 2:
                ((czb) ((ww3) this.b).c).R();
                return;
            case 3:
                ((ezb) this.b).a();
                return;
            case 4:
                pzb pzbVar = (pzb) this.b;
                pzbVar.P = true;
                pzbVar.M.onFirstFrameRendered();
                return;
            case 5:
                ArrayList arrayList = ((tzb) this.b).a;
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    ((View) arrayList.get(i5)).setVisibility(8);
                    if (arrayList.get(i5) instanceof yd2) {
                        ((yd2) arrayList.get(i5)).x3(false, false);
                        ((yd2) arrayList.get(i5)).z3(false, false, false);
                    }
                }
                return;
            case 6:
                Drawable drawable = (Drawable) this.b;
                p0c.d = null;
                p0c.M();
                if (!p0c.b) {
                    p0c.i(drawable);
                    p0c.g(drawable);
                }
                xw7.e().k(xw7.H4, new Object[0]);
                return;
            case 7:
                p3c p3cVar = (p3c) this.b;
                p3cVar.E = -1;
                while (true) {
                    yd2[] yd2VarArr = p3cVar.r;
                    if (i4 >= yd2VarArr.length) {
                        return;
                    }
                    yd2 yd2Var = yd2VarArr[i4];
                    if (yd2Var != null) {
                        yd2Var.invalidate();
                    }
                    i4++;
                }
            case 8:
                v3c v3cVar = (v3c) this.b;
                v3cVar.K = null;
                v3cVar.I.animate().scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(a73.f).start();
                return;
            case 9:
                ((a5c) this.b).b();
                return;
            case 10:
                e5c e5cVar = (e5c) this.b;
                try {
                    int round = Math.round(((e5cVar.h * e5cVar.g.getInteger("sample-rate")) / e5cVar.b) / 5.0f);
                    MediaCodec createDecoderByType = MediaCodec.createDecoderByType(e5cVar.g.getString("mime"));
                    if (createDecoderByType != null) {
                        createDecoderByType.configure(e5cVar.g, (Surface) null, (MediaCrypto) null, 0);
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
                                int readSampleData = e5cVar.f.readSampleData(createDecoderByType.getInputBuffer(dequeueInputBuffer), 0);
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
                                        zf4.g(e, z2);
                                        return;
                                    }
                                } else {
                                    i = i3;
                                    z3 = z6;
                                    j = 2500;
                                    z = z5;
                                    bufferInfo = bufferInfo2;
                                    createDecoderByType.queueInputBuffer(dequeueInputBuffer, 0, readSampleData, e5cVar.f.getSampleTime(), 0);
                                    e5cVar.f.advance();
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
                                    zf4.g(e, z2);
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
                                                if (i12 >= sArr.length || i11 >= e5cVar.b) {
                                                    short[] sArr2 = new short[sArr.length];
                                                    bm.g3(new b29((Object) e5cVar, (Object) sArr, i12, (byte) 29));
                                                    i8 = i11;
                                                    sArr = sArr2;
                                                }
                                                if (i11 >= e5cVar.d.length) {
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
                                        synchronized (e5cVar.i) {
                                            if (!e5cVar.j) {
                                                if (!z6 && i14 < e5cVar.b) {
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
                            synchronized (e5cVar.i) {
                            }
                        }
                        createDecoderByType.stop();
                        createDecoderByType.release();
                        e5cVar.f.release();
                        return;
                    }
                    return;
                } catch (Exception e3) {
                    e = e3;
                    z = z5;
                }
                break;
            case 11:
                g5c g5cVar = (g5c) this.b;
                k5c k5cVar = g5cVar.c;
                if (k5cVar != null) {
                    long j2 = k5cVar.a;
                    if (j2 > 0) {
                        g5cVar.e = j2;
                        g5cVar.l.w();
                        return;
                    }
                    return;
                }
                return;
            case 12:
                mac macVar = (mac) this.b;
                ViewPropertyAnimator duration = macVar.animate().alpha(0.0f).setListener(new eeb(macVar, (byte) 13)).setDuration(300L);
                macVar.b = duration;
                duration.start();
                return;
            case 13:
                cbc cbcVar = (cbc) this.b;
                cqc cqcVar = cbcVar.b;
                if (cqcVar != null) {
                    cqcVar.a(Long.valueOf(cbcVar.a.u));
                    return;
                }
                return;
            case 14:
                ((wbc) this.b).J.r.f();
                return;
            case 15:
                ((ecc) this.b).b.E0();
                return;
            case 16:
                kec kecVar = (kec) ((uma) this.b).c;
                if (kecVar.i()) {
                    kecVar.j();
                    return;
                }
                return;
            case 17:
                ((jfc) this.b).i();
                return;
            case 18:
                ((zgc) this.b).c.setVisibility(8);
                return;
            case 19:
                ((bt1) this.b).c.presentFragment(new yo9());
                return;
            case 20:
                aic aicVar = (aic) this.b;
                pk7 pk7Var = aicVar.n;
                String string = pk7Var.a4.getString("translating_dialog_languages2", null);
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
                                    str3 = xu2.l(1, 0, str3);
                                    z4 = true;
                                }
                                if ("null".equals(str2)) {
                                    str2 = null;
                                }
                                if ("null".equals(str3)) {
                                    str3 = null;
                                }
                                if (str2 != null) {
                                    aicVar.e.put(Long.valueOf(parseLong), str2);
                                    if (!aicVar.w(str2)) {
                                        aicVar.a.put(parseLong, Boolean.valueOf(!z4));
                                        aicVar.b.add(Long.valueOf(parseLong));
                                    }
                                    if (str3 != null) {
                                        aicVar.d.put(Long.valueOf(parseLong), str3);
                                    }
                                }
                            }
                        }
                    }
                    Set<String> stringSet = pk7Var.a4.getStringSet("hidden_translation_at", null);
                    if (stringSet != null) {
                        Iterator<String> it = stringSet.iterator();
                        while (it.hasNext()) {
                            try {
                                aicVar.h.add(Long.valueOf(Long.parseLong(it.next())));
                            } catch (Exception e4) {
                                zf4.g(e4, true);
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            case 21:
                ((oic) this.b).requestLayout();
                return;
            case 22:
                ((wkc) this.b).f();
                return;
            case 23:
                xlc xlcVar = ((ylc) this.b).a;
                if (xlcVar != null) {
                    xlcVar.l();
                    return;
                }
                return;
            case 24:
                UndoView undoView = (UndoView) this.b;
                int i15 = UndoView.j0;
                try {
                    undoView.f.performHapticFeedback(3, 2);
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 25:
                wmc wmcVar = (wmc) this.b;
                int i16 = wmc.T1;
                wmcVar.U0();
                return;
            case 26:
                ((hnc) this.b).invalidateSelf();
                return;
            case 27:
                a();
                return;
            case 28:
                b();
                return;
            default:
                oj4 oj4Var = ((bsc) this.b).b;
                if (oj4Var != null) {
                    oj4Var.b(false, true, false);
                    return;
                }
                return;
        }
    }
}
