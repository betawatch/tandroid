// default package

import android.content.Context;
import android.os.Looper;
import android.os.SystemClock;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class cz9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l0a b;

    public /* synthetic */ cz9(l0a l0aVar, byte b) {
        this.a = b;
        this.b = l0aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j;
        k0a k0aVar;
        byte b = this.a;
        byte b2 = 4;
        byte b3 = 1;
        l0a l0aVar = this.b;
        switch (b) {
            case 0:
                bm.f3(new cz9(l0aVar, b3));
                break;
            case 1:
                fz9.a0.remove(l0aVar);
                break;
            case 2:
                g11 g11Var = l0aVar.e;
                ArrayDeque arrayDeque = l0aVar.j;
                if (!l0aVar.h && l0aVar.f != null) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    k0a k0aVar2 = l0aVar.g;
                    boolean z = k0aVar2 != null && k0aVar2.b();
                    long j2 = -1;
                    if (z) {
                        l0aVar.p = -1L;
                    } else {
                        j2 = l0aVar.p;
                        if (j2 < 0) {
                            l0aVar.p = elapsedRealtime;
                            j2 = elapsedRealtime;
                        }
                    }
                    boolean z2 = z || elapsedRealtime - j2 < 1500;
                    if (z2 != l0aVar.o) {
                        l0aVar.o = z2;
                        l0aVar.q = elapsedRealtime;
                        l0aVar.a("video ".concat(z2 ? "on" : "off"));
                        l0aVar.f.r1((!z2 || (k0aVar = l0aVar.g) == null) ? null : k0aVar.getSurface());
                        g11Var.getClass();
                        g11Var.E = z2 ? (byte) 2 : (byte) 1;
                    }
                    int l0 = l0aVar.f.l0();
                    if (l0 > 1) {
                        int i = l0 - 1;
                        l0aVar.f.P(0, i);
                        for (int i2 = 0; i2 < i && !arrayDeque.isEmpty(); i2++) {
                            arrayDeque.pollFirst();
                        }
                    }
                    int l02 = l0aVar.f.l0();
                    Iterator it = arrayDeque.iterator();
                    int i3 = 0;
                    while (true) {
                        if (it.hasNext()) {
                            Long l = (Long) it.next();
                            int i4 = i3 + 1;
                            if (i3 == l02) {
                                j = Math.max(0L, l0aVar.f.n()) + l.longValue();
                            } else {
                                i3 = i4;
                            }
                        } else {
                            j = -1;
                        }
                    }
                    boolean z3 = l0aVar.f.h() == 3 && l0aVar.f.s();
                    long j3 = l0aVar.q;
                    boolean z4 = j3 >= 0 && elapsedRealtime - j3 < 500;
                    if (j >= 0 && (z3 || !z4)) {
                        g11Var.p = j;
                        boolean z5 = g11Var.q;
                        g11Var.q = z3;
                        if (z3 && !g11Var.t) {
                            g11Var.t = true;
                            g11Var.B();
                        }
                        if (g11Var.c == 4 || g11Var.g >= 0 || g11Var.f < 0) {
                            g11Var.E();
                        } else {
                            if (z3) {
                                g11Var.u = false;
                            } else if (g11Var.t && !g11Var.h && !g11Var.u) {
                                g11Var.h = true;
                                g11Var.i++;
                                v01 v01Var = g11Var.a;
                                StringBuilder o = zs8.o(j, "stall at ", ", buffered to ");
                                o.append(g11Var.f);
                                v01Var.a(o.toString());
                                g11Var.E();
                                g11Var.j();
                                g11Var.w();
                            }
                            if (z3 && !z5 && g11Var.h) {
                                g11Var.h = false;
                            }
                            g11Var.E();
                            g11Var.j();
                            g11Var.w();
                        }
                    }
                    l0aVar.b.postDelayed(l0aVar.n, 100L);
                    break;
                }
                break;
            default:
                if (!l0aVar.h) {
                    HashMap hashMap = new HashMap();
                    hashMap.put(zo8.c.a, 144179200);
                    af3.a(ov7.d3, 0, "bufferForPlaybackMs", "0");
                    af3.a(ov7.d3, 0, "bufferForPlaybackAfterRebufferMs", "0");
                    af3.a(1000, ov7.d3, "minBufferMs", "bufferForPlaybackMs");
                    af3.a(1000, ov7.d3, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
                    af3.a(30000, 1000, "maxBufferMs", "minBufferMs");
                    af3.a(ov7.d3, 0, "bufferForPlaybackMs", "0");
                    af3.a(ov7.d3, 0, "bufferForPlaybackAfterRebufferMs", "0");
                    af3.a(1000, ov7.d3, "minBufferMs", "bufferForPlaybackMs");
                    af3.a(1000, ov7.d3, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
                    af3.a(30000, 1000, "maxBufferMs", "minBufferMs");
                    af3 af3Var = new af3(new lg0(), 1000, 1000, 30000, 30000, ov7.d3, ov7.d3, ov7.d3, ov7.d3, true, hashMap);
                    Context context = a.b;
                    b94 b94Var = new b94(context, new df3(new i0a(a.b), b2), new j10(context, b3));
                    Looper looper = l0aVar.a.getLooper();
                    a7f.p(!b94Var.A);
                    looper.getClass();
                    b94Var.i = looper;
                    b94Var.b(af3Var);
                    o94 a = b94Var.a();
                    l0aVar.f = a;
                    a.i0(new y00(3, 0, 1, 1, false, 0, true), false);
                    l0aVar.f.R(l0aVar.i);
                    l0aVar.f.m.a(new j40(l0aVar, r4));
                    k0a k0aVar3 = l0aVar.g;
                    if (k0aVar3 != null && l0aVar.o) {
                        l0aVar.f.r1(k0aVar3.getSurface());
                    }
                    l0aVar.f.V(true);
                    g11 g11Var2 = l0aVar.e;
                    if (g11Var2.c == 0) {
                        g11Var2.a.a("start");
                        g11Var2.y();
                    }
                    l0aVar.b.postDelayed(l0aVar.n, 100L);
                    break;
                }
                break;
        }
    }
}
