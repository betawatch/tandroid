// default package

import android.os.Looper;
import android.os.SystemClock;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class c7a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m8a b;

    public /* synthetic */ c7a(m8a m8aVar, byte b) {
        this.a = b;
        this.b = m8aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j;
        l8a l8aVar;
        byte b = this.a;
        byte b2 = 1;
        m8a m8aVar = this.b;
        switch (b) {
            case 0:
                an.h3(new c7a(m8aVar, b2));
                break;
            case 1:
                f7a.d0.remove(m8aVar);
                break;
            case 2:
                p21 p21Var = m8aVar.e;
                ArrayDeque arrayDeque = m8aVar.j;
                if (!m8aVar.h && m8aVar.f != null) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    l8a l8aVar2 = m8aVar.g;
                    boolean z = l8aVar2 != null && l8aVar2.b();
                    long j2 = -1;
                    if (z) {
                        m8aVar.p = -1L;
                    } else {
                        j2 = m8aVar.p;
                        if (j2 < 0) {
                            m8aVar.p = elapsedRealtime;
                            j2 = elapsedRealtime;
                        }
                    }
                    boolean z2 = z || elapsedRealtime - j2 < 1500;
                    if (z2 != m8aVar.o) {
                        m8aVar.o = z2;
                        m8aVar.q = elapsedRealtime;
                        m8aVar.a("video ".concat(z2 ? "on" : "off"));
                        m8aVar.f.u1((!z2 || (l8aVar = m8aVar.g) == null) ? null : l8aVar.getSurface());
                        p21Var.getClass();
                        p21Var.E = z2 ? (byte) 2 : (byte) 1;
                    }
                    int l0 = m8aVar.f.l0();
                    if (l0 > 1) {
                        int i = l0 - 1;
                        m8aVar.f.P(0, i);
                        for (int i2 = 0; i2 < i && !arrayDeque.isEmpty(); i2++) {
                            arrayDeque.pollFirst();
                        }
                    }
                    int l02 = m8aVar.f.l0();
                    Iterator it = arrayDeque.iterator();
                    int i3 = 0;
                    while (true) {
                        if (it.hasNext()) {
                            Long l = (Long) it.next();
                            int i4 = i3 + 1;
                            if (i3 == l02) {
                                j = Math.max(0L, m8aVar.f.j()) + l.longValue();
                            } else {
                                i3 = i4;
                            }
                        } else {
                            j = -1;
                        }
                    }
                    boolean z3 = m8aVar.f.h() == 3 && m8aVar.f.s();
                    long j3 = m8aVar.q;
                    boolean z4 = j3 >= 0 && elapsedRealtime - j3 < 500;
                    if (j >= 0 && (z3 || !z4)) {
                        p21Var.p = j;
                        boolean z5 = p21Var.q;
                        p21Var.q = z3;
                        if (z3 && !p21Var.t) {
                            p21Var.t = true;
                            p21Var.B();
                        }
                        if (p21Var.c == 4 || p21Var.g >= 0 || p21Var.f < 0) {
                            p21Var.E();
                        } else {
                            if (z3) {
                                p21Var.u = false;
                            } else if (p21Var.t && !p21Var.h && !p21Var.u) {
                                p21Var.h = true;
                                p21Var.i++;
                                e21 e21Var = p21Var.a;
                                StringBuilder o = g09.o(j, "stall at ", ", buffered to ");
                                o.append(p21Var.f);
                                e21Var.a(o.toString());
                                p21Var.E();
                                p21Var.j();
                                p21Var.w();
                            }
                            if (z3 && !z5 && p21Var.h) {
                                p21Var.h = false;
                            }
                            p21Var.E();
                            p21Var.j();
                            p21Var.w();
                        }
                    }
                    m8aVar.b.postDelayed(m8aVar.n, 100L);
                    break;
                }
                break;
            default:
                if (!m8aVar.h) {
                    HashMap hashMap = new HashMap();
                    hashMap.put(ew8.c.a, 144179200);
                    ph3.a(q28.d3, 0, "bufferForPlaybackMs", "0");
                    ph3.a(q28.d3, 0, "bufferForPlaybackAfterRebufferMs", "0");
                    ph3.a(1000, q28.d3, "minBufferMs", "bufferForPlaybackMs");
                    ph3.a(1000, q28.d3, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
                    ph3.a(30000, 1000, "maxBufferMs", "minBufferMs");
                    ph3.a(q28.d3, 0, "bufferForPlaybackMs", "0");
                    ph3.a(q28.d3, 0, "bufferForPlaybackAfterRebufferMs", "0");
                    ph3.a(1000, q28.d3, "minBufferMs", "bufferForPlaybackMs");
                    ph3.a(1000, q28.d3, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
                    ph3.a(30000, 1000, "maxBufferMs", "minBufferMs");
                    ph3 ph3Var = new ph3(new uh0(), 1000, 1000, 30000, 30000, q28.d3, q28.d3, q28.d3, q28.d3, true, hashMap);
                    cd4 cd4Var = new cd4(a.b, new j8a(a.b));
                    Looper looper = m8aVar.a.getLooper();
                    v2h.q(!cd4Var.A);
                    looper.getClass();
                    cd4Var.i = looper;
                    cd4Var.c(ph3Var);
                    sd4 a = cd4Var.a();
                    m8aVar.f = a;
                    a.i0(new c20(3, 0, 1, 1, false, 0, true), false);
                    m8aVar.f.R(m8aVar.i);
                    m8aVar.f.m.a(new r50(m8aVar, r4));
                    l8a l8aVar3 = m8aVar.g;
                    if (l8aVar3 != null && m8aVar.o) {
                        m8aVar.f.u1(l8aVar3.getSurface());
                    }
                    m8aVar.f.V(true);
                    p21 p21Var2 = m8aVar.e;
                    if (p21Var2.c == 0) {
                        p21Var2.a.a("start");
                        p21Var2.y();
                    }
                    m8aVar.b.postDelayed(m8aVar.n, 100L);
                    break;
                }
                break;
        }
    }
}
