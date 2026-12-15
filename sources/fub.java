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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class fub implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fub(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0118, code lost:
    
        r17 = r7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        boolean z;
        int i;
        long j;
        MediaCodec.BufferInfo bufferInfo;
        int i2;
        short s;
        n2c n2cVar = (n2c) this.b;
        try {
            int round = Math.round(((n2cVar.h * n2cVar.g.getInteger("sample-rate")) / n2cVar.b) / 5.0f);
            MediaCodec createDecoderByType = MediaCodec.createDecoderByType(n2cVar.g.getString("mime"));
            if (createDecoderByType != null) {
                byte b = 0;
                createDecoderByType.configure(n2cVar.g, (Surface) null, (MediaCrypto) null, 0);
                createDecoderByType.start();
                createDecoderByType.getInputBuffers();
                createDecoderByType.getOutputBuffers();
                short[] sArr = new short[32];
                boolean z2 = false;
                int i3 = 0;
                int i4 = 0;
                int i5 = 0;
                short s2 = 0;
                int i6 = -1;
                while (true) {
                    MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
                    int dequeueInputBuffer = createDecoderByType.dequeueInputBuffer(2500L);
                    if (dequeueInputBuffer >= 0) {
                        int readSampleData = n2cVar.f.readSampleData(createDecoderByType.getInputBuffer(dequeueInputBuffer), 0);
                        if (readSampleData < 0) {
                            i = round;
                            j = 2500;
                            z = true;
                            try {
                                createDecoderByType.queueInputBuffer(dequeueInputBuffer, 0, 0, 0L, 4);
                                bufferInfo = bufferInfo2;
                                z2 = true;
                            } catch (Exception e) {
                                e = e;
                                cg4.g(e, z);
                                return;
                            }
                        } else {
                            i = round;
                            j = 2500;
                            z = true;
                            bufferInfo = bufferInfo2;
                            createDecoderByType.queueInputBuffer(dequeueInputBuffer, 0, readSampleData, n2cVar.f.getSampleTime(), 0);
                            n2cVar.f.advance();
                        }
                    } else {
                        i = round;
                        j = 2500;
                        bufferInfo = bufferInfo2;
                        z = true;
                    }
                    if (i6 >= 0) {
                        createDecoderByType.getOutputBuffer(i6).position(0);
                    }
                    i6 = createDecoderByType.dequeueOutputBuffer(bufferInfo, j);
                    while (i6 != -1 && !z2) {
                        if (i6 >= 0) {
                            ByteBuffer outputBuffer = createDecoderByType.getOutputBuffer(i6);
                            if (outputBuffer != null && bufferInfo.size > 0) {
                                int i7 = i5;
                                while (true) {
                                    if (outputBuffer.remaining() <= 0) {
                                        i2 = i;
                                        break;
                                    }
                                    short s3 = (short) (((outputBuffer.get() & 255) << 8) | (outputBuffer.get() & 255));
                                    i2 = i;
                                    if (i7 >= i2) {
                                        sArr[i3 - i4] = s2;
                                        i3++;
                                        int i8 = i3 - i4;
                                        if (i8 >= sArr.length || i3 >= n2cVar.b) {
                                            short[] sArr2 = new short[sArr.length];
                                            bm.f3(new m2c(n2cVar, sArr, i8, b));
                                            sArr = sArr2;
                                            i4 = i3;
                                        }
                                        if (i3 >= n2cVar.d.length) {
                                            i5 = 0;
                                            s2 = 0;
                                            break;
                                        } else {
                                            s = 0;
                                            i7 = 0;
                                        }
                                    } else {
                                        s = s2;
                                    }
                                    s2 = s < s3 ? s3 : s;
                                    i7++;
                                    if (outputBuffer.remaining() < 8) {
                                        break;
                                    }
                                    outputBuffer.position(outputBuffer.position() + 8);
                                    i = i2;
                                }
                            } else {
                                i2 = i;
                            }
                            createDecoderByType.releaseOutputBuffer(i6, false);
                            if ((bufferInfo.flags & 4) != 0) {
                                z2 = z;
                                break;
                            }
                        } else {
                            i2 = i;
                            if (i6 == -3) {
                                createDecoderByType.getOutputBuffers();
                            }
                        }
                        i6 = createDecoderByType.dequeueOutputBuffer(bufferInfo, 2500L);
                        i = i2;
                    }
                    i2 = i;
                    synchronized (n2cVar.i) {
                        if (!n2cVar.j) {
                            if (z2 || i3 >= n2cVar.b) {
                                break;
                            } else {
                                round = i2;
                            }
                        } else {
                            break;
                        }
                    }
                }
                createDecoderByType.stop();
                createDecoderByType.release();
                n2cVar.f.release();
            }
        } catch (Exception e2) {
            e = e2;
            z = true;
        }
    }

    private final void b() {
        boolean z;
        String str;
        it2 it2Var = (it2) this.b;
        synchronized (((AtomicMarkableReference) it2Var.h)) {
            z = false;
            if (((AtomicMarkableReference) it2Var.h).isMarked()) {
                str = (String) ((AtomicMarkableReference) it2Var.h).getReference();
                ((AtomicMarkableReference) it2Var.h).set(str, false);
                z = true;
            } else {
                str = null;
            }
        }
        if (z) {
            ((hm7) it2Var.a).i((String) it2Var.c, str);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        Map map = null;
        int i = 0;
        switch (this.a) {
            case 0:
                jub jubVar = (jub) this.b;
                w37 w37Var = jubVar.b;
                int i2 = glc.t0;
                jubVar.c = i2;
                jubVar.d = bm.d1(mj7.s1(i2).Z3, "auto_lastSelectedDialog", 0L);
                jubVar.e = false;
                jubVar.f = false;
                jubVar.g.clear();
                jubVar.h.b();
                jubVar.i.b();
                jubVar.j.b();
                jubVar.k.b();
                jubVar.l.b();
                try {
                    w37Var.p0(null);
                    ((j37) w37Var.b).a.setQueueTitle(null);
                    return;
                } catch (Throwable unused) {
                    return;
                }
            case 1:
                sv7.f(((iub) this.b).g.c).k(sv7.i2, 0);
                return;
            case 2:
                bm.H3(((yvb) this.b).s0);
                return;
            case 3:
                twb twbVar = (twb) this.b;
                twbVar.C.invalidate();
                twbVar.R();
                return;
            case 4:
                ((twb) ((vw3) this.b).c).R();
                return;
            case 5:
                ((vwb) this.b).a();
                return;
            case 6:
                gxb gxbVar = (gxb) this.b;
                gxbVar.P = true;
                gxbVar.M.onFirstFrameRendered();
                return;
            case 7:
                ArrayList arrayList = ((kxb) this.b).a;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    ((View) arrayList.get(i3)).setVisibility(8);
                    if (arrayList.get(i3) instanceof yd2) {
                        ((yd2) arrayList.get(i3)).o3(false, false);
                        ((yd2) arrayList.get(i3)).q3(false, false, false);
                    }
                }
                return;
            case 8:
                Drawable drawable = (Drawable) this.b;
                eyb.d = null;
                eyb.L();
                if (!eyb.b) {
                    eyb.i(drawable);
                    eyb.g(drawable);
                }
                sv7.e().k(sv7.E4, new Object[0]);
                return;
            case 9:
                d1c d1cVar = (d1c) this.b;
                d1cVar.E = -1;
                while (true) {
                    yd2[] yd2VarArr = d1cVar.r;
                    if (i >= yd2VarArr.length) {
                        return;
                    }
                    yd2 yd2Var = yd2VarArr[i];
                    if (yd2Var != null) {
                        yd2Var.invalidate();
                    }
                    i++;
                }
            case 10:
                j1c j1cVar = (j1c) this.b;
                j1cVar.K = null;
                j1cVar.I.animate().scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(f73.f).start();
                return;
            case 11:
                a();
                return;
            case 12:
                p2c p2cVar = (p2c) this.b;
                s2c s2cVar = p2cVar.c;
                if (s2cVar != null) {
                    long j = s2cVar.a;
                    if (j > 0) {
                        p2cVar.e = j;
                        p2cVar.l.q();
                        return;
                    }
                    return;
                }
                return;
            case 13:
                ((s2c) this.b).c();
                return;
            case 14:
                v7c v7cVar = (v7c) this.b;
                ViewPropertyAnimator duration = v7cVar.animate().alpha(0.0f).setListener(new icb(v7cVar, (byte) 13)).setDuration(300L);
                v7cVar.b = duration;
                duration.start();
                return;
            case 15:
                l8c l8cVar = (l8c) this.b;
                zmc zmcVar = l8cVar.b;
                if (zmcVar != null) {
                    zmcVar.a(Long.valueOf(l8cVar.a.u));
                    return;
                }
                return;
            case 16:
                ((f9c) this.b).J.r.f();
                return;
            case 17:
                ((n9c) this.b).b.E0();
                return;
            case 18:
                tbc tbcVar = (tbc) ((iaa) this.b).c;
                if (tbcVar.i()) {
                    tbcVar.j();
                    return;
                }
                return;
            case 19:
                ((tcc) this.b).i();
                return;
            case 20:
                ((iec) this.b).c.setVisibility(8);
                return;
            case 21:
                ((it1) this.b).c.presentFragment(new zm9());
                return;
            case 22:
                jfc jfcVar = (jfc) this.b;
                mj7 mj7Var = jfcVar.n;
                String string = mj7Var.a4.getString("translating_dialog_languages2", null);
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
                                    z = false;
                                } else {
                                    str3 = zu2.l(1, 0, str3);
                                    z = true;
                                }
                                if ("null".equals(str2)) {
                                    str2 = null;
                                }
                                if ("null".equals(str3)) {
                                    str3 = null;
                                }
                                if (str2 != null) {
                                    jfcVar.e.put(Long.valueOf(parseLong), str2);
                                    if (!jfcVar.w(str2)) {
                                        jfcVar.a.put(parseLong, Boolean.valueOf(!z));
                                        jfcVar.b.add(Long.valueOf(parseLong));
                                    }
                                    if (str3 != null) {
                                        jfcVar.d.put(Long.valueOf(parseLong), str3);
                                    }
                                }
                            }
                        }
                    }
                    Set<String> stringSet = mj7Var.a4.getStringSet("hidden_translation_at", null);
                    if (stringSet != null) {
                        Iterator<String> it = stringSet.iterator();
                        while (it.hasNext()) {
                            try {
                                jfcVar.h.add(Long.valueOf(Long.parseLong(it.next())));
                            } catch (Exception e) {
                                cg4.g(e, true);
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            case 23:
                ((xfc) this.b).requestLayout();
                return;
            case 24:
                ((gic) this.b).f();
                return;
            case 25:
                hjc hjcVar = ((ijc) this.b).a;
                if (hjcVar != null) {
                    hjcVar.i();
                    return;
                }
                return;
            case 26:
                UndoView undoView = (UndoView) this.b;
                int i4 = UndoView.j0;
                try {
                    undoView.f.performHapticFeedback(3, 2);
                    return;
                } catch (Exception unused2) {
                    return;
                }
            case 27:
                ((nkc) this.b).invalidateSelf();
                return;
            case 28:
                b();
                return;
            default:
                wl4 wl4Var = (wl4) this.b;
                ((AtomicReference) wl4Var.c).set(null);
                synchronized (wl4Var) {
                    if (((AtomicMarkableReference) wl4Var.b).isMarked()) {
                        map = ((i46) ((AtomicMarkableReference) wl4Var.b).getReference()).a();
                        AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) wl4Var.b;
                        atomicMarkableReference.set((i46) atomicMarkableReference.getReference(), false);
                    }
                }
                if (map != null) {
                    it2 it2Var = (it2) wl4Var.d;
                    ((hm7) it2Var.a).h((String) it2Var.c, map, wl4Var.a);
                    return;
                }
                return;
        }
    }
}
