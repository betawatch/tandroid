// default package

import android.os.Looper;
import android.os.SystemClock;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class dq9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ir9 b;

    public /* synthetic */ dq9(ir9 ir9Var, byte b) {
        this.a = b;
        this.b = ir9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j;
        hr9 hr9Var;
        byte b = this.a;
        byte b2 = 1;
        ir9 ir9Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new dq9(ir9Var, b2));
                break;
            case 1:
                fq9.d0.remove(ir9Var);
                break;
            case 2:
                z01 z01Var = ir9Var.e;
                ArrayDeque arrayDeque = ir9Var.j;
                if (!ir9Var.h && ir9Var.f != null) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    hr9 hr9Var2 = ir9Var.g;
                    boolean z = hr9Var2 != null && hr9Var2.b();
                    long j2 = -1;
                    if (z) {
                        ir9Var.p = -1L;
                    } else {
                        j2 = ir9Var.p;
                        if (j2 < 0) {
                            ir9Var.p = elapsedRealtime;
                            j2 = elapsedRealtime;
                        }
                    }
                    boolean z2 = z || elapsedRealtime - j2 < 1500;
                    if (z2 != ir9Var.o) {
                        ir9Var.o = z2;
                        ir9Var.q = elapsedRealtime;
                        ir9Var.d("video ".concat(z2 ? "on" : "off"));
                        ir9Var.f.u1((!z2 || (hr9Var = ir9Var.g) == null) ? null : hr9Var.getSurface());
                        z01Var.getClass();
                        z01Var.E = z2 ? (byte) 2 : (byte) 1;
                    }
                    int l0 = ir9Var.f.l0();
                    if (l0 > 1) {
                        int i = l0 - 1;
                        ir9Var.f.P(0, i);
                        for (int i2 = 0; i2 < i && !arrayDeque.isEmpty(); i2++) {
                            arrayDeque.pollFirst();
                        }
                    }
                    int l02 = ir9Var.f.l0();
                    Iterator it = arrayDeque.iterator();
                    int i3 = 0;
                    while (true) {
                        if (it.hasNext()) {
                            Long l = (Long) it.next();
                            int i4 = i3 + 1;
                            if (i3 == l02) {
                                j = Math.max(0L, ir9Var.f.l()) + l.longValue();
                            } else {
                                i3 = i4;
                            }
                        } else {
                            j = -1;
                        }
                    }
                    boolean z3 = ir9Var.f.h() == 3 && ir9Var.f.s();
                    long j3 = ir9Var.q;
                    boolean z4 = j3 >= 0 && elapsedRealtime - j3 < 500;
                    if (j >= 0 && (z3 || !z4)) {
                        z01Var.p = j;
                        boolean z5 = z01Var.q;
                        z01Var.q = z3;
                        if (z3 && !z01Var.t) {
                            z01Var.t = true;
                            z01Var.B();
                        }
                        if (z01Var.c == 4 || z01Var.g >= 0 || z01Var.f < 0) {
                            z01Var.E();
                        } else {
                            if (z3) {
                                z01Var.u = false;
                            } else if (z01Var.t && !z01Var.h && !z01Var.u) {
                                z01Var.h = true;
                                z01Var.i++;
                                o01 o01Var = z01Var.a;
                                StringBuilder o = qm8.o(j, "stall at ", ", buffered to ");
                                o.append(z01Var.f);
                                o01Var.d(o.toString());
                                z01Var.E();
                                z01Var.j();
                                z01Var.w();
                            }
                            if (z3 && !z5 && z01Var.h) {
                                z01Var.h = false;
                            }
                            z01Var.E();
                            z01Var.j();
                            z01Var.w();
                        }
                    }
                    ir9Var.b.postDelayed(ir9Var.n, 100L);
                    break;
                }
                break;
            default:
                if (!ir9Var.h) {
                    HashMap hashMap = new HashMap();
                    hashMap.put(yi8.c.a, 144179200);
                    bc3.a(jq7.d3, 0, "bufferForPlaybackMs", "0");
                    bc3.a(jq7.d3, 0, "bufferForPlaybackAfterRebufferMs", "0");
                    bc3.a(1000, jq7.d3, "minBufferMs", "bufferForPlaybackMs");
                    bc3.a(1000, jq7.d3, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
                    bc3.a(30000, 1000, "maxBufferMs", "minBufferMs");
                    bc3.a(jq7.d3, 0, "bufferForPlaybackMs", "0");
                    bc3.a(jq7.d3, 0, "bufferForPlaybackAfterRebufferMs", "0");
                    bc3.a(1000, jq7.d3, "minBufferMs", "bufferForPlaybackMs");
                    bc3.a(1000, jq7.d3, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
                    bc3.a(30000, 1000, "maxBufferMs", "minBufferMs");
                    bc3 bc3Var = new bc3(new ug0(), 1000, 1000, 30000, 30000, jq7.d3, jq7.d3, jq7.d3, jq7.d3, true, hashMap);
                    w54 w54Var = new w54(a.b, new fr9(a.b));
                    Looper looper = ir9Var.a.getLooper();
                    d7i.q(!w54Var.A);
                    looper.getClass();
                    w54Var.i = looper;
                    w54Var.c(bc3Var);
                    m64 a = w54Var.a();
                    ir9Var.f = a;
                    a.i0(new h10(3, 0, 1, 1, false, 0, true), false);
                    ir9Var.f.R(ir9Var.i);
                    ir9Var.f.m.a(new w40(ir9Var, r4));
                    hr9 hr9Var3 = ir9Var.g;
                    if (hr9Var3 != null && ir9Var.o) {
                        ir9Var.f.u1(hr9Var3.getSurface());
                    }
                    ir9Var.f.V(true);
                    z01 z01Var2 = ir9Var.e;
                    if (z01Var2.c == 0) {
                        z01Var2.a.d("start");
                        z01Var2.y();
                    }
                    ir9Var.b.postDelayed(ir9Var.n, 100L);
                    break;
                }
                break;
        }
    }
}
