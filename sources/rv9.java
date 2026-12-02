// default package

import android.content.Context;
import android.os.Looper;
import android.os.SystemClock;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
                ol.d3(new rv9(bx9Var, b3));
                break;
            case 1:
                uv9.a0.remove(bx9Var);
                break;
            case 2:
                v01 v01Var = bx9Var.e;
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
                        v01Var.getClass();
                        v01Var.E = z2 ? (byte) 2 : (byte) 1;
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
                        v01Var.p = j;
                        boolean z5 = v01Var.q;
                        v01Var.q = z3;
                        if (z3 && !v01Var.t) {
                            v01Var.t = true;
                            v01Var.B();
                        }
                        if (v01Var.c == 4 || v01Var.g >= 0 || v01Var.f < 0) {
                            v01Var.E();
                        } else {
                            if (z3) {
                                v01Var.u = false;
                            } else if (v01Var.t && !v01Var.h && !v01Var.u) {
                                v01Var.h = true;
                                v01Var.i++;
                                k01 k01Var = v01Var.a;
                                StringBuilder o = op8.o(j, "stall at ", ", buffered to ");
                                o.append(v01Var.f);
                                k01Var.c(o.toString());
                                v01Var.E();
                                v01Var.j();
                                v01Var.w();
                            }
                            if (z3 && !z5 && v01Var.h) {
                                v01Var.h = false;
                            }
                            v01Var.E();
                            v01Var.j();
                            v01Var.w();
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
                    de3.a(es7.d3, 0, "bufferForPlaybackMs", "0");
                    de3.a(es7.d3, 0, "bufferForPlaybackAfterRebufferMs", "0");
                    de3.a(1000, es7.d3, "minBufferMs", "bufferForPlaybackMs");
                    de3.a(1000, es7.d3, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
                    de3.a(30000, 1000, "maxBufferMs", "minBufferMs");
                    de3.a(es7.d3, 0, "bufferForPlaybackMs", "0");
                    de3.a(es7.d3, 0, "bufferForPlaybackAfterRebufferMs", "0");
                    de3.a(1000, es7.d3, "minBufferMs", "bufferForPlaybackMs");
                    de3.a(1000, es7.d3, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
                    de3.a(30000, 1000, "maxBufferMs", "minBufferMs");
                    de3 de3Var = new de3(new zf0(), 1000, 1000, 30000, 30000, es7.d3, es7.d3, es7.d3, es7.d3, true, hashMap);
                    Context context = a.b;
                    g84 g84Var = new g84(context, new ge3(new yw9(a.b), b2), new y00(context, b3));
                    Looper looper = bx9Var.a.getLooper();
                    w2f.p(!g84Var.A);
                    looper.getClass();
                    g84Var.i = looper;
                    g84Var.b(de3Var);
                    t84 a = g84Var.a();
                    bx9Var.f = a;
                    a.i0(new n00(3, 0, 1, 1, false, 0, true), false);
                    bx9Var.f.R(bx9Var.i);
                    bx9Var.f.m.a(new y30(bx9Var, r4));
                    ax9 ax9Var3 = bx9Var.g;
                    if (ax9Var3 != null && bx9Var.o) {
                        bx9Var.f.r1(ax9Var3.getSurface());
                    }
                    bx9Var.f.V(true);
                    v01 v01Var2 = bx9Var.e;
                    if (v01Var2.c == 0) {
                        v01Var2.a.c("start");
                        v01Var2.y();
                    }
                    bx9Var.b.postDelayed(bx9Var.n, 100L);
                    break;
                }
                break;
        }
    }
}
