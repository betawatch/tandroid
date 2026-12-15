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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class cub implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cub(Object obj, byte b) {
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
        l2c l2cVar = (l2c) this.b;
        try {
            int round = Math.round(((l2cVar.h * l2cVar.g.getInteger("sample-rate")) / l2cVar.b) / 5.0f);
            MediaCodec createDecoderByType = MediaCodec.createDecoderByType(l2cVar.g.getString("mime"));
            if (createDecoderByType != null) {
                byte b = 0;
                createDecoderByType.configure(l2cVar.g, (Surface) null, (MediaCrypto) null, 0);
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
                        int readSampleData = l2cVar.f.readSampleData(createDecoderByType.getInputBuffer(dequeueInputBuffer), 0);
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
                                bg4.g(e, z);
                                return;
                            }
                        } else {
                            i = round;
                            j = 2500;
                            z = true;
                            bufferInfo = bufferInfo2;
                            createDecoderByType.queueInputBuffer(dequeueInputBuffer, 0, readSampleData, l2cVar.f.getSampleTime(), 0);
                            l2cVar.f.advance();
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
                                        if (i8 >= sArr.length || i3 >= l2cVar.b) {
                                            short[] sArr2 = new short[sArr.length];
                                            bm.f3(new k2c(l2cVar, sArr, i8, b));
                                            sArr = sArr2;
                                            i4 = i3;
                                        }
                                        if (i3 >= l2cVar.d.length) {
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
                    synchronized (l2cVar.i) {
                        if (!l2cVar.j) {
                            if (z2 || i3 >= l2cVar.b) {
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
                l2cVar.f.release();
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
            ((gm7) it2Var.a).i((String) it2Var.c, str);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        Map map = null;
        int i = 0;
        switch (this.a) {
            case 0:
                hub hubVar = (hub) this.b;
                v37 v37Var = hubVar.b;
                int i2 = dlc.t0;
                hubVar.c = i2;
                hubVar.d = bm.d1(lj7.s1(i2).Z3, "auto_lastSelectedDialog", 0L);
                hubVar.e = false;
                hubVar.f = false;
                hubVar.g.clear();
                hubVar.h.b();
                hubVar.i.b();
                hubVar.j.b();
                hubVar.k.b();
                hubVar.l.b();
                try {
                    v37Var.p0(null);
                    ((i37) v37Var.b).a.setQueueTitle(null);
                    return;
                } catch (Throwable unused) {
                    return;
                }
            case 1:
                rv7.f(((gub) this.b).g.c).k(rv7.i2, 0);
                return;
            case 2:
                bm.H3(((wvb) this.b).s0);
                return;
            case 3:
                rwb rwbVar = (rwb) this.b;
                rwbVar.C.invalidate();
                rwbVar.R();
                return;
            case 4:
                ((rwb) ((uw3) this.b).c).R();
                return;
            case 5:
                ((twb) this.b).a();
                return;
            case 6:
                exb exbVar = (exb) this.b;
                exbVar.P = true;
                exbVar.M.onFirstFrameRendered();
                return;
            case 7:
                ArrayList arrayList = ((ixb) this.b).a;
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
                cyb.d = null;
                cyb.L();
                if (!cyb.b) {
                    cyb.i(drawable);
                    cyb.g(drawable);
                }
                rv7.e().k(rv7.E4, new Object[0]);
                return;
            case 9:
                b1c b1cVar = (b1c) this.b;
                b1cVar.E = -1;
                while (true) {
                    yd2[] yd2VarArr = b1cVar.r;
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
                h1c h1cVar = (h1c) this.b;
                h1cVar.K = null;
                h1cVar.I.animate().scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(f73.f).start();
                return;
            case 11:
                a();
                return;
            case 12:
                n2c n2cVar = (n2c) this.b;
                q2c q2cVar = n2cVar.c;
                if (q2cVar != null) {
                    long j = q2cVar.a;
                    if (j > 0) {
                        n2cVar.e = j;
                        n2cVar.l.q();
                        return;
                    }
                    return;
                }
                return;
            case 13:
                ((q2c) this.b).c();
                return;
            case 14:
                t7c t7cVar = (t7c) this.b;
                ViewPropertyAnimator duration = t7cVar.animate().alpha(0.0f).setListener(new hcb(t7cVar, (byte) 13)).setDuration(300L);
                t7cVar.b = duration;
                duration.start();
                return;
            case 15:
                j8c j8cVar = (j8c) this.b;
                xmc xmcVar = j8cVar.b;
                if (xmcVar != null) {
                    xmcVar.a(Long.valueOf(j8cVar.a.u));
                    return;
                }
                return;
            case 16:
                ((d9c) this.b).J.r.f();
                return;
            case 17:
                ((l9c) this.b).b.E0();
                return;
            case 18:
                rbc rbcVar = (rbc) ((haa) this.b).c;
                if (rbcVar.i()) {
                    rbcVar.j();
                    return;
                }
                return;
            case 19:
                ((rcc) this.b).i();
                return;
            case 20:
                ((gec) this.b).c.setVisibility(8);
                return;
            case 21:
                ((it1) this.b).c.presentFragment(new ym9());
                return;
            case 22:
                hfc hfcVar = (hfc) this.b;
                lj7 lj7Var = hfcVar.n;
                String string = lj7Var.a4.getString("translating_dialog_languages2", null);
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
                                    hfcVar.e.put(Long.valueOf(parseLong), str2);
                                    if (!hfcVar.w(str2)) {
                                        hfcVar.a.put(parseLong, Boolean.valueOf(!z));
                                        hfcVar.b.add(Long.valueOf(parseLong));
                                    }
                                    if (str3 != null) {
                                        hfcVar.d.put(Long.valueOf(parseLong), str3);
                                    }
                                }
                            }
                        }
                    }
                    Set<String> stringSet = lj7Var.a4.getStringSet("hidden_translation_at", null);
                    if (stringSet != null) {
                        Iterator<String> it = stringSet.iterator();
                        while (it.hasNext()) {
                            try {
                                hfcVar.h.add(Long.valueOf(Long.parseLong(it.next())));
                            } catch (Exception e) {
                                bg4.g(e, true);
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            case 23:
                ((vfc) this.b).requestLayout();
                return;
            case 24:
                ((eic) this.b).f();
                return;
            case 25:
                fjc fjcVar = ((gjc) this.b).a;
                if (fjcVar != null) {
                    fjcVar.i();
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
                ((lkc) this.b).invalidateSelf();
                return;
            case 28:
                b();
                return;
            default:
                vl4 vl4Var = (vl4) this.b;
                ((AtomicReference) vl4Var.c).set(null);
                synchronized (vl4Var) {
                    if (((AtomicMarkableReference) vl4Var.b).isMarked()) {
                        map = ((h46) ((AtomicMarkableReference) vl4Var.b).getReference()).a();
                        AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) vl4Var.b;
                        atomicMarkableReference.set((h46) atomicMarkableReference.getReference(), false);
                    }
                }
                if (map != null) {
                    it2 it2Var = (it2) vl4Var.d;
                    ((gm7) it2Var.a).h((String) it2Var.c, map, vl4Var.a);
                    return;
                }
                return;
        }
    }
}
