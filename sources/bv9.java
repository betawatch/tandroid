// default package

import android.content.Context;
import android.os.Looper;
import android.os.SystemClock;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final /* synthetic */ class bv9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mw9 b;

    public /* synthetic */ bv9(mw9 mw9Var, byte b) {
        this.a = b;
        this.b = mw9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j;
        lw9 lw9Var;
        byte b = this.a;
        byte b2 = 4;
        byte b3 = 1;
        mw9 mw9Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new bv9(mw9Var, b3));
                break;
            case 1:
                ev9.a0.remove(mw9Var);
                break;
            case 2:
                j01 j01Var = mw9Var.e;
                ArrayDeque arrayDeque = mw9Var.j;
                if (!mw9Var.h && mw9Var.f != null) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    lw9 lw9Var2 = mw9Var.g;
                    boolean z = lw9Var2 != null && lw9Var2.b();
                    long j2 = -1;
                    if (z) {
                        mw9Var.p = -1L;
                    } else {
                        j2 = mw9Var.p;
                        if (j2 < 0) {
                            mw9Var.p = elapsedRealtime;
                            j2 = elapsedRealtime;
                        }
                    }
                    boolean z2 = z || elapsedRealtime - j2 < 1500;
                    if (z2 != mw9Var.o) {
                        mw9Var.o = z2;
                        mw9Var.q = elapsedRealtime;
                        mw9Var.c("video ".concat(z2 ? "on" : "off"));
                        mw9Var.f.r1((!z2 || (lw9Var = mw9Var.g) == null) ? null : lw9Var.getSurface());
                        j01Var.getClass();
                        j01Var.E = z2 ? (byte) 2 : (byte) 1;
                    }
                    int l0 = mw9Var.f.l0();
                    if (l0 > 1) {
                        int i = l0 - 1;
                        mw9Var.f.P(0, i);
                        for (int i2 = 0; i2 < i && !arrayDeque.isEmpty(); i2++) {
                            arrayDeque.pollFirst();
                        }
                    }
                    int l02 = mw9Var.f.l0();
                    Iterator it = arrayDeque.iterator();
                    int i3 = 0;
                    while (true) {
                        if (it.hasNext()) {
                            Long l = (Long) it.next();
                            int i4 = i3 + 1;
                            if (i3 == l02) {
                                j = Math.max(0L, mw9Var.f.k()) + l.longValue();
                            } else {
                                i3 = i4;
                            }
                        } else {
                            j = -1;
                        }
                    }
                    boolean z3 = mw9Var.f.h() == 3 && mw9Var.f.s();
                    long j3 = mw9Var.q;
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
                                StringBuilder o = zo8.o(j, "stall at ", ", buffered to ");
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
                    mw9Var.b.postDelayed(mw9Var.n, 100L);
                    break;
                }
                break;
            default:
                if (!mw9Var.h) {
                    HashMap hashMap = new HashMap();
                    hashMap.put(yk8.c.a, 144179200);
                    kd3.a(or7.d3, 0, "bufferForPlaybackMs", "0");
                    kd3.a(or7.d3, 0, "bufferForPlaybackAfterRebufferMs", "0");
                    kd3.a(1000, or7.d3, "minBufferMs", "bufferForPlaybackMs");
                    kd3.a(1000, or7.d3, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
                    kd3.a(30000, 1000, "maxBufferMs", "minBufferMs");
                    kd3.a(or7.d3, 0, "bufferForPlaybackMs", "0");
                    kd3.a(or7.d3, 0, "bufferForPlaybackAfterRebufferMs", "0");
                    kd3.a(1000, or7.d3, "minBufferMs", "bufferForPlaybackMs");
                    kd3.a(1000, or7.d3, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
                    kd3.a(30000, 1000, "maxBufferMs", "minBufferMs");
                    kd3 kd3Var = new kd3(new mf0(), 1000, 1000, 30000, 30000, or7.d3, or7.d3, or7.d3, or7.d3, true, hashMap);
                    Context context = a.b;
                    l74 l74Var = new l74(context, new nd3(new jw9(a.b), b2), new l00(context, b3));
                    Looper looper = mw9Var.a.getLooper();
                    y1f.p(!l74Var.A);
                    looper.getClass();
                    l74Var.i = looper;
                    l74Var.b(kd3Var);
                    y74 a = l74Var.a();
                    mw9Var.f = a;
                    a.i0(new a00(3, 0, 1, 1, false, 0, true), false);
                    mw9Var.f.R(mw9Var.i);
                    mw9Var.f.m.a(new l30(mw9Var, r4));
                    lw9 lw9Var3 = mw9Var.g;
                    if (lw9Var3 != null && mw9Var.o) {
                        mw9Var.f.r1(lw9Var3.getSurface());
                    }
                    mw9Var.f.V(true);
                    j01 j01Var2 = mw9Var.e;
                    if (j01Var2.c == 0) {
                        j01Var2.a.c("start");
                        j01Var2.y();
                    }
                    mw9Var.b.postDelayed(mw9Var.n, 100L);
                    break;
                }
                break;
        }
    }
}
