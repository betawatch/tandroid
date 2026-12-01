// default package

import android.content.Context;
import android.os.Looper;
import android.os.SystemClock;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class av9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lw9 b;

    public /* synthetic */ av9(lw9 lw9Var, byte b) {
        this.a = b;
        this.b = lw9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j;
        kw9 kw9Var;
        byte b = this.a;
        byte b2 = 4;
        byte b3 = 1;
        lw9 lw9Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new av9(lw9Var, b3));
                break;
            case 1:
                dv9.a0.remove(lw9Var);
                break;
            case 2:
                j01 j01Var = lw9Var.e;
                ArrayDeque arrayDeque = lw9Var.j;
                if (!lw9Var.h && lw9Var.f != null) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    kw9 kw9Var2 = lw9Var.g;
                    boolean z = kw9Var2 != null && kw9Var2.b();
                    long j2 = -1;
                    if (z) {
                        lw9Var.p = -1L;
                    } else {
                        j2 = lw9Var.p;
                        if (j2 < 0) {
                            lw9Var.p = elapsedRealtime;
                            j2 = elapsedRealtime;
                        }
                    }
                    boolean z2 = z || elapsedRealtime - j2 < 1500;
                    if (z2 != lw9Var.o) {
                        lw9Var.o = z2;
                        lw9Var.q = elapsedRealtime;
                        lw9Var.c("video ".concat(z2 ? "on" : "off"));
                        lw9Var.f.r1((!z2 || (kw9Var = lw9Var.g) == null) ? null : kw9Var.getSurface());
                        j01Var.getClass();
                        j01Var.E = z2 ? (byte) 2 : (byte) 1;
                    }
                    int l0 = lw9Var.f.l0();
                    if (l0 > 1) {
                        int i = l0 - 1;
                        lw9Var.f.P(0, i);
                        for (int i2 = 0; i2 < i && !arrayDeque.isEmpty(); i2++) {
                            arrayDeque.pollFirst();
                        }
                    }
                    int l02 = lw9Var.f.l0();
                    Iterator it = arrayDeque.iterator();
                    int i3 = 0;
                    while (true) {
                        if (it.hasNext()) {
                            Long l = (Long) it.next();
                            int i4 = i3 + 1;
                            if (i3 == l02) {
                                j = Math.max(0L, lw9Var.f.k()) + l.longValue();
                            } else {
                                i3 = i4;
                            }
                        } else {
                            j = -1;
                        }
                    }
                    boolean z3 = lw9Var.f.h() == 3 && lw9Var.f.s();
                    long j3 = lw9Var.q;
                    boolean z4 = j3 >= 0 && elapsedRealtime - j3 < 500;
                    if (j >= 0 && (z3 || !z4)) {
                        j01Var.p = j;
                        boolean z5 = j01Var.q;
                        j01Var.q = z3;
                        if (z3 && !j01Var.t) {
                            j01Var.t = true;
                            j01Var.B();
                        }
                        if (j01Var.c == 4 || j01Var.g >= 0 || j01Var.f < 0) {
                            j01Var.E();
                        } else {
                            if (z3) {
                                j01Var.u = false;
                            } else if (j01Var.t && !j01Var.h && !j01Var.u) {
                                j01Var.h = true;
                                j01Var.i++;
                                yz0 yz0Var = j01Var.a;
                                StringBuilder o = yo8.o(j, "stall at ", ", buffered to ");
                                o.append(j01Var.f);
                                yz0Var.c(o.toString());
                                j01Var.E();
                                j01Var.j();
                                j01Var.w();
                            }
                            if (z3 && !z5 && j01Var.h) {
                                j01Var.h = false;
                            }
                            j01Var.E();
                            j01Var.j();
                            j01Var.w();
                        }
                    }
                    lw9Var.b.postDelayed(lw9Var.n, 100L);
                    break;
                }
                break;
            default:
                if (!lw9Var.h) {
                    HashMap hashMap = new HashMap();
                    hashMap.put(wk8.c.a, 144179200);
                    kd3.a(nr7.d3, 0, "bufferForPlaybackMs", "0");
                    kd3.a(nr7.d3, 0, "bufferForPlaybackAfterRebufferMs", "0");
                    kd3.a(1000, nr7.d3, "minBufferMs", "bufferForPlaybackMs");
                    kd3.a(1000, nr7.d3, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
                    kd3.a(30000, 1000, "maxBufferMs", "minBufferMs");
                    kd3.a(nr7.d3, 0, "bufferForPlaybackMs", "0");
                    kd3.a(nr7.d3, 0, "bufferForPlaybackAfterRebufferMs", "0");
                    kd3.a(1000, nr7.d3, "minBufferMs", "bufferForPlaybackMs");
                    kd3.a(1000, nr7.d3, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
                    kd3.a(30000, 1000, "maxBufferMs", "minBufferMs");
                    kd3 kd3Var = new kd3(new mf0(), 1000, 1000, 30000, 30000, nr7.d3, nr7.d3, nr7.d3, nr7.d3, true, hashMap);
                    Context context = a.b;
                    m74 m74Var = new m74(context, new nd3(new iw9(a.b), b2), new l00(context, b3));
                    Looper looper = lw9Var.a.getLooper();
                    x1f.p(!m74Var.A);
                    looper.getClass();
                    m74Var.i = looper;
                    m74Var.b(kd3Var);
                    z74 a = m74Var.a();
                    lw9Var.f = a;
                    a.i0(new a00(3, 0, 1, 1, false, 0, true), false);
                    lw9Var.f.R(lw9Var.i);
                    lw9Var.f.m.a(new l30(lw9Var, r4));
                    kw9 kw9Var3 = lw9Var.g;
                    if (kw9Var3 != null && lw9Var.o) {
                        lw9Var.f.r1(kw9Var3.getSurface());
                    }
                    lw9Var.f.V(true);
                    j01 j01Var2 = lw9Var.e;
                    if (j01Var2.c == 0) {
                        j01Var2.a.c("start");
                        j01Var2.y();
                    }
                    lw9Var.b.postDelayed(lw9Var.n, 100L);
                    break;
                }
                break;
        }
    }
}
