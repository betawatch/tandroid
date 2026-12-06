// default package

import android.content.Context;
import android.os.Looper;
import android.os.SystemClock;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class jx9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uy9 b;

    public /* synthetic */ jx9(uy9 uy9Var, byte b) {
        this.a = b;
        this.b = uy9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j;
        ty9 ty9Var;
        byte b = this.a;
        byte b2 = 4;
        byte b3 = 1;
        uy9 uy9Var = this.b;
        switch (b) {
            case 0:
                ul.e3(new jx9(uy9Var, b3));
                break;
            case 1:
                nx9.a0.remove(uy9Var);
                break;
            case 2:
                b11 b11Var = uy9Var.e;
                ArrayDeque arrayDeque = uy9Var.j;
                if (!uy9Var.h && uy9Var.f != null) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    ty9 ty9Var2 = uy9Var.g;
                    boolean z = ty9Var2 != null && ty9Var2.b();
                    long j2 = -1;
                    if (z) {
                        uy9Var.p = -1L;
                    } else {
                        j2 = uy9Var.p;
                        if (j2 < 0) {
                            uy9Var.p = elapsedRealtime;
                            j2 = elapsedRealtime;
                        }
                    }
                    boolean z2 = z || elapsedRealtime - j2 < 1500;
                    if (z2 != uy9Var.o) {
                        uy9Var.o = z2;
                        uy9Var.q = elapsedRealtime;
                        uy9Var.a("video ".concat(z2 ? "on" : "off"));
                        uy9Var.f.r1((!z2 || (ty9Var = uy9Var.g) == null) ? null : ty9Var.getSurface());
                        b11Var.getClass();
                        b11Var.E = z2 ? (byte) 2 : (byte) 1;
                    }
                    int l0 = uy9Var.f.l0();
                    if (l0 > 1) {
                        int i = l0 - 1;
                        uy9Var.f.P(0, i);
                        for (int i2 = 0; i2 < i && !arrayDeque.isEmpty(); i2++) {
                            arrayDeque.pollFirst();
                        }
                    }
                    int l02 = uy9Var.f.l0();
                    Iterator it = arrayDeque.iterator();
                    int i3 = 0;
                    while (true) {
                        if (it.hasNext()) {
                            Long l = (Long) it.next();
                            int i4 = i3 + 1;
                            if (i3 == l02) {
                                j = Math.max(0L, uy9Var.f.k()) + l.longValue();
                            } else {
                                i3 = i4;
                            }
                        } else {
                            j = -1;
                        }
                    }
                    boolean z3 = uy9Var.f.h() == 3 && uy9Var.f.s();
                    long j3 = uy9Var.q;
                    boolean z4 = j3 >= 0 && elapsedRealtime - j3 < 500;
                    if (j >= 0 && (z3 || !z4)) {
                        b11Var.p = j;
                        boolean z5 = b11Var.q;
                        b11Var.q = z3;
                        if (z3 && !b11Var.t) {
                            b11Var.t = true;
                            b11Var.B();
                        }
                        if (b11Var.c == 4 || b11Var.g >= 0 || b11Var.f < 0) {
                            b11Var.E();
                        } else {
                            if (z3) {
                                b11Var.u = false;
                            } else if (b11Var.t && !b11Var.h && !b11Var.u) {
                                b11Var.h = true;
                                b11Var.i++;
                                q01 q01Var = b11Var.a;
                                StringBuilder o = er8.o(j, "stall at ", ", buffered to ");
                                o.append(b11Var.f);
                                q01Var.a(o.toString());
                                b11Var.E();
                                b11Var.j();
                                b11Var.w();
                            }
                            if (z3 && !z5 && b11Var.h) {
                                b11Var.h = false;
                            }
                            b11Var.E();
                            b11Var.j();
                            b11Var.w();
                        }
                    }
                    uy9Var.b.postDelayed(uy9Var.n, 100L);
                    break;
                }
                break;
            default:
                if (!uy9Var.h) {
                    HashMap hashMap = new HashMap();
                    hashMap.put(cn8.c.a, 144179200);
                    je3.a(yt7.d3, 0, "bufferForPlaybackMs", "0");
                    je3.a(yt7.d3, 0, "bufferForPlaybackAfterRebufferMs", "0");
                    je3.a(1000, yt7.d3, "minBufferMs", "bufferForPlaybackMs");
                    je3.a(1000, yt7.d3, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
                    je3.a(30000, 1000, "maxBufferMs", "minBufferMs");
                    je3.a(yt7.d3, 0, "bufferForPlaybackMs", "0");
                    je3.a(yt7.d3, 0, "bufferForPlaybackAfterRebufferMs", "0");
                    je3.a(1000, yt7.d3, "minBufferMs", "bufferForPlaybackMs");
                    je3.a(1000, yt7.d3, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
                    je3.a(30000, 1000, "maxBufferMs", "minBufferMs");
                    je3 je3Var = new je3(new fg0(), 1000, 1000, 30000, 30000, yt7.d3, yt7.d3, yt7.d3, yt7.d3, true, hashMap);
                    Context context = a.b;
                    k84 k84Var = new k84(context, new me3(new ry9(a.b), b2), new e10(context, b3));
                    Looper looper = uy9Var.a.getLooper();
                    u4f.p(!k84Var.A);
                    looper.getClass();
                    k84Var.i = looper;
                    k84Var.b(je3Var);
                    x84 a = k84Var.a();
                    uy9Var.f = a;
                    a.i0(new t00(3, 0, 1, 1, false, 0, true), false);
                    uy9Var.f.R(uy9Var.i);
                    uy9Var.f.m.a(new e40(uy9Var, r4));
                    ty9 ty9Var3 = uy9Var.g;
                    if (ty9Var3 != null && uy9Var.o) {
                        uy9Var.f.r1(ty9Var3.getSurface());
                    }
                    uy9Var.f.V(true);
                    b11 b11Var2 = uy9Var.e;
                    if (b11Var2.c == 0) {
                        b11Var2.a.a("start");
                        b11Var2.y();
                    }
                    uy9Var.b.postDelayed(uy9Var.n, 100L);
                    break;
                }
                break;
        }
    }
}
