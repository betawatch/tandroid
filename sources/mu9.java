// default package

import android.os.Looper;
import android.os.SystemClock;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class mu9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qv9 b;

    public /* synthetic */ mu9(qv9 qv9Var, byte b) {
        this.a = b;
        this.b = qv9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j;
        pv9 pv9Var;
        byte b = this.a;
        byte b2 = 1;
        qv9 qv9Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new mu9(qv9Var, b2));
                break;
            case 1:
                ou9.d0.remove(qv9Var);
                break;
            case 2:
                e11 e11Var = qv9Var.e;
                ArrayDeque arrayDeque = qv9Var.j;
                if (!qv9Var.h && qv9Var.f != null) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    pv9 pv9Var2 = qv9Var.g;
                    boolean z = pv9Var2 != null && pv9Var2.b();
                    long j2 = -1;
                    if (z) {
                        qv9Var.p = -1L;
                    } else {
                        j2 = qv9Var.p;
                        if (j2 < 0) {
                            qv9Var.p = elapsedRealtime;
                            j2 = elapsedRealtime;
                        }
                    }
                    boolean z2 = z || elapsedRealtime - j2 < 1500;
                    if (z2 != qv9Var.o) {
                        qv9Var.o = z2;
                        qv9Var.q = elapsedRealtime;
                        qv9Var.d("video ".concat(z2 ? "on" : "off"));
                        qv9Var.f.u1((!z2 || (pv9Var = qv9Var.g) == null) ? null : pv9Var.getSurface());
                        e11Var.getClass();
                        e11Var.E = z2 ? (byte) 2 : (byte) 1;
                    }
                    int l0 = qv9Var.f.l0();
                    if (l0 > 1) {
                        int i = l0 - 1;
                        qv9Var.f.P(0, i);
                        for (int i2 = 0; i2 < i && !arrayDeque.isEmpty(); i2++) {
                            arrayDeque.pollFirst();
                        }
                    }
                    int l02 = qv9Var.f.l0();
                    Iterator it = arrayDeque.iterator();
                    int i3 = 0;
                    while (true) {
                        if (it.hasNext()) {
                            Long l = (Long) it.next();
                            int i4 = i3 + 1;
                            if (i3 == l02) {
                                j = Math.max(0L, qv9Var.f.k()) + l.longValue();
                            } else {
                                i3 = i4;
                            }
                        } else {
                            j = -1;
                        }
                    }
                    boolean z3 = qv9Var.f.h() == 3 && qv9Var.f.s();
                    long j3 = qv9Var.q;
                    boolean z4 = j3 >= 0 && elapsedRealtime - j3 < 500;
                    if (j >= 0 && (z3 || !z4)) {
                        e11Var.p = j;
                        boolean z5 = e11Var.q;
                        e11Var.q = z3;
                        if (z3 && !e11Var.t) {
                            e11Var.t = true;
                            e11Var.B();
                        }
                        if (e11Var.c == 4 || e11Var.g >= 0 || e11Var.f < 0) {
                            e11Var.E();
                        } else {
                            if (z3) {
                                e11Var.u = false;
                            } else if (e11Var.t && !e11Var.h && !e11Var.u) {
                                e11Var.h = true;
                                e11Var.i++;
                                t01 t01Var = e11Var.a;
                                StringBuilder o = qp8.o(j, "stall at ", ", buffered to ");
                                o.append(e11Var.f);
                                t01Var.d(o.toString());
                                e11Var.E();
                                e11Var.j();
                                e11Var.w();
                            }
                            if (z3 && !z5 && e11Var.h) {
                                e11Var.h = false;
                            }
                            e11Var.E();
                            e11Var.j();
                            e11Var.w();
                        }
                    }
                    qv9Var.b.postDelayed(qv9Var.n, 100L);
                    break;
                }
                break;
            default:
                if (!qv9Var.h) {
                    HashMap hashMap = new HashMap();
                    hashMap.put(sl8.c.a, 144179200);
                    fd3.a(ws7.d3, 0, "bufferForPlaybackMs", "0");
                    fd3.a(ws7.d3, 0, "bufferForPlaybackAfterRebufferMs", "0");
                    fd3.a(1000, ws7.d3, "minBufferMs", "bufferForPlaybackMs");
                    fd3.a(1000, ws7.d3, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
                    fd3.a(30000, 1000, "maxBufferMs", "minBufferMs");
                    fd3.a(ws7.d3, 0, "bufferForPlaybackMs", "0");
                    fd3.a(ws7.d3, 0, "bufferForPlaybackAfterRebufferMs", "0");
                    fd3.a(1000, ws7.d3, "minBufferMs", "bufferForPlaybackMs");
                    fd3.a(1000, ws7.d3, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
                    fd3.a(30000, 1000, "maxBufferMs", "minBufferMs");
                    fd3 fd3Var = new fd3(new vg0(), 1000, 1000, 30000, 30000, ws7.d3, ws7.d3, ws7.d3, ws7.d3, true, hashMap);
                    o74 o74Var = new o74(a.b, new nv9(a.b));
                    Looper looper = qv9Var.a.getLooper();
                    a7i.q(!o74Var.A);
                    looper.getClass();
                    o74Var.i = looper;
                    o74Var.c(fd3Var);
                    e84 a = o74Var.a();
                    qv9Var.f = a;
                    a.i0(new i10(3, 0, 1, 1, false, 0, true), false);
                    qv9Var.f.R(qv9Var.i);
                    qv9Var.f.m.a(new x40(qv9Var, r4));
                    pv9 pv9Var3 = qv9Var.g;
                    if (pv9Var3 != null && qv9Var.o) {
                        qv9Var.f.u1(pv9Var3.getSurface());
                    }
                    qv9Var.f.V(true);
                    e11 e11Var2 = qv9Var.e;
                    if (e11Var2.c == 0) {
                        e11Var2.a.d("start");
                        e11Var2.y();
                    }
                    qv9Var.b.postDelayed(qv9Var.n, 100L);
                    break;
                }
                break;
        }
    }
}
