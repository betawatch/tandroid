// default package

import android.content.Context;
import android.os.Looper;
import android.os.SystemClock;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class rv9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bx9 b;

    public /* synthetic */ rv9(bx9 bx9Var, byte b) {
        this.a = b;
        this.b = bx9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j;
        ax9 ax9Var;
        byte b = this.a;
        byte b2 = 4;
        byte b3 = 1;
        bx9 bx9Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new rv9(bx9Var, b3));
                break;
            case 1:
                uv9.a0.remove(bx9Var);
                break;
            case 2:
                w01 w01Var = bx9Var.e;
                ArrayDeque arrayDeque = bx9Var.j;
                if (!bx9Var.h && bx9Var.f != null) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    ax9 ax9Var2 = bx9Var.g;
                    boolean z = ax9Var2 != null && ax9Var2.b();
                    long j2 = -1;
                    if (z) {
                        bx9Var.p = -1L;
                    } else {
                        j2 = bx9Var.p;
                        if (j2 < 0) {
                            bx9Var.p = elapsedRealtime;
                            j2 = elapsedRealtime;
                        }
                    }
                    boolean z2 = z || elapsedRealtime - j2 < 1500;
                    if (z2 != bx9Var.o) {
                        bx9Var.o = z2;
                        bx9Var.q = elapsedRealtime;
                        bx9Var.c("video ".concat(z2 ? "on" : "off"));
                        bx9Var.f.r1((!z2 || (ax9Var = bx9Var.g) == null) ? null : ax9Var.getSurface());
                        w01Var.getClass();
                        w01Var.E = z2 ? (byte) 2 : (byte) 1;
                    }
                    int l0 = bx9Var.f.l0();
                    if (l0 > 1) {
                        int i = l0 - 1;
                        bx9Var.f.P(0, i);
                        for (int i2 = 0; i2 < i && !arrayDeque.isEmpty(); i2++) {
                            arrayDeque.pollFirst();
                        }
                    }
                    int l02 = bx9Var.f.l0();
                    Iterator it = arrayDeque.iterator();
                    int i3 = 0;
                    while (true) {
                        if (it.hasNext()) {
                            Long l = (Long) it.next();
                            int i4 = i3 + 1;
                            if (i3 == l02) {
                                j = Math.max(0L, bx9Var.f.k()) + l.longValue();
                            } else {
                                i3 = i4;
                            }
                        } else {
                            j = -1;
                        }
                    }
                    boolean z3 = bx9Var.f.h() == 3 && bx9Var.f.s();
                    long j3 = bx9Var.q;
                    boolean z4 = j3 >= 0 && elapsedRealtime - j3 < 500;
                    if (j >= 0 && (z3 || !z4)) {
                        w01Var.p = j;
                        boolean z5 = w01Var.q;
                        w01Var.q = z3;
                        if (z3 && !w01Var.t) {
                            w01Var.t = true;
                            w01Var.B();
                        }
                        if (w01Var.c == 4 || w01Var.g >= 0 || w01Var.f < 0) {
                            w01Var.E();
                        } else {
                            if (z3) {
                                w01Var.u = false;
                            } else if (w01Var.t && !w01Var.h && !w01Var.u) {
                                w01Var.h = true;
                                w01Var.i++;
                                l01 l01Var = w01Var.a;
                                StringBuilder o = op8.o(j, "stall at ", ", buffered to ");
                                o.append(w01Var.f);
                                l01Var.c(o.toString());
                                w01Var.E();
                                w01Var.j();
                                w01Var.w();
                            }
                            if (z3 && !z5 && w01Var.h) {
                                w01Var.h = false;
                            }
                            w01Var.E();
                            w01Var.j();
                            w01Var.w();
                        }
                    }
                    bx9Var.b.postDelayed(bx9Var.n, 100L);
                    break;
                }
                break;
            default:
                if (!bx9Var.h) {
                    HashMap hashMap = new HashMap();
                    hashMap.put(ol8.c.a, 144179200);
                    ee3.a(es7.d3, 0, "bufferForPlaybackMs", "0");
                    ee3.a(es7.d3, 0, "bufferForPlaybackAfterRebufferMs", "0");
                    ee3.a(1000, es7.d3, "minBufferMs", "bufferForPlaybackMs");
                    ee3.a(1000, es7.d3, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
                    ee3.a(30000, 1000, "maxBufferMs", "minBufferMs");
                    ee3.a(es7.d3, 0, "bufferForPlaybackMs", "0");
                    ee3.a(es7.d3, 0, "bufferForPlaybackAfterRebufferMs", "0");
                    ee3.a(1000, es7.d3, "minBufferMs", "bufferForPlaybackMs");
                    ee3.a(1000, es7.d3, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
                    ee3.a(30000, 1000, "maxBufferMs", "minBufferMs");
                    ee3 ee3Var = new ee3(new ag0(), 1000, 1000, 30000, 30000, es7.d3, es7.d3, es7.d3, es7.d3, true, hashMap);
                    Context context = a.b;
                    h84 h84Var = new h84(context, new he3(new yw9(a.b), b2), new z00(context, b3));
                    Looper looper = bx9Var.a.getLooper();
                    v2f.p(!h84Var.A);
                    looper.getClass();
                    h84Var.i = looper;
                    h84Var.b(ee3Var);
                    u84 a = h84Var.a();
                    bx9Var.f = a;
                    a.i0(new o00(3, 0, 1, 1, false, 0, true), false);
                    bx9Var.f.R(bx9Var.i);
                    bx9Var.f.m.a(new z30(bx9Var, r4));
                    ax9 ax9Var3 = bx9Var.g;
                    if (ax9Var3 != null && bx9Var.o) {
                        bx9Var.f.r1(ax9Var3.getSurface());
                    }
                    bx9Var.f.V(true);
                    w01 w01Var2 = bx9Var.e;
                    if (w01Var2.c == 0) {
                        w01Var2.a.c("start");
                        w01Var2.y();
                    }
                    bx9Var.b.postDelayed(bx9Var.n, 100L);
                    break;
                }
                break;
        }
    }
}
