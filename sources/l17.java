// default package

import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class l17 extends Handler {
    public boolean a;
    public boolean b;
    public final /* synthetic */ n17 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l17(n17 n17Var, Looper looper) {
        super(looper);
        this.c = n17Var;
        this.a = true;
        this.b = true;
    }

    public final void a(boolean z, boolean z2) {
        boolean z3 = false;
        this.a = this.a && z;
        if (this.b && z2) {
            z3 = true;
        }
        this.b = z3;
        if (hasMessages(1)) {
            return;
        }
        sendEmptyMessage(1);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        n17 n17Var;
        boolean z;
        vr5 vr5Var;
        cu cuVar;
        int i;
        l07 l07Var;
        t8f t8fVar;
        boolean z2;
        int i2;
        n17 n17Var2 = this.c;
        i37 i37Var = n17Var2.g;
        boolean z3 = true;
        if (message.what != 1) {
            scg.f(message.what, "Invalid message what=");
            return;
        }
        ul8 ul8Var = n17Var2.s;
        n17Var2.t();
        zye T0 = n17Var2.t.T0();
        n17Var2.t();
        ul8 c = ul8Var.c(T0, n17Var2.t.R0(), n17Var2.s.k);
        n17Var2.s = c;
        boolean z4 = this.a;
        boolean z5 = this.b;
        ul8 b0 = i37Var.b0(c);
        oh2 oh2Var = i37Var.b;
        ul8 a0 = i37Var.a0(b0);
        t8f t8fVar2 = a0.F;
        zye zyeVar = a0.j;
        vr5 t = oh2Var.t();
        cu cuVar2 = (cu) oh2Var.c;
        int i3 = 0;
        while (i3 < t.size()) {
            l07 l07Var2 = (l07) t.get(i3);
            try {
                if (oh2Var.B(l07Var2)) {
                    oh2Var.O();
                    et2 et2Var = (et2) cuVar2.get(l07Var2);
                    et2Var.getClass();
                    zye zyeVar2 = et2Var.h;
                    oh2Var.O();
                    et2 et2Var2 = (et2) cuVar2.get(l07Var2);
                    et2Var2.getClass();
                    t8f t8fVar3 = et2Var2.i;
                    boolean z6 = (z4 && zyeVar.equals(zyeVar2)) ? z3 : false;
                    if (z5 && t8fVar2.equals(t8fVar3)) {
                        t8fVar = t8fVar3;
                        z2 = z3;
                    } else {
                        t8fVar = t8fVar3;
                        z2 = false;
                    }
                    a01 x = oh2Var.x(l07Var2);
                    if (x == null) {
                        if (!n17Var2.g(l07Var2)) {
                            break;
                        } else {
                            i2 = 0;
                        }
                    } else {
                        i2 = x.l();
                    }
                    oh2Var.O();
                    oh2Var.O();
                    oh2Var.O();
                    et2 et2Var3 = (et2) cuVar2.get(l07Var2);
                    jl8 jl8Var = et2Var3 != null ? et2Var3.e : null;
                    n17Var2.t();
                    jl8 a = z3i.a(jl8Var, n17Var2.t.q());
                    vr5Var = t;
                    try {
                        k07 k07Var = l07Var2.e;
                        k07Var.getClass();
                        z = z4;
                        l07Var = l07Var2;
                        boolean z7 = z6;
                        n17Var = n17Var2;
                        cuVar = cuVar2;
                        int i4 = i2;
                        i = i3;
                        try {
                            k07Var.m(i4, a0, a, z7, z2);
                            zye zyeVar3 = z7 ? zyeVar2 : zyeVar;
                            t8f t8fVar4 = z2 ? t8fVar : t8fVar2;
                            oh2Var.O();
                            et2 et2Var4 = (et2) cuVar.get(l07Var);
                            if (et2Var4 != null) {
                                et2Var4.h = zyeVar3;
                                et2Var4.i = t8fVar4;
                            }
                        } catch (DeadObjectException unused) {
                            i37Var.b.I(l07Var);
                            i3 = i + 1;
                            z4 = z;
                            cuVar2 = cuVar;
                            t = vr5Var;
                            n17Var2 = n17Var;
                            z3 = true;
                        } catch (RemoteException e) {
                            e = e;
                            log.h("MediaSessionImpl", "Exception in " + l07Var, e);
                            i3 = i + 1;
                            z4 = z;
                            cuVar2 = cuVar;
                            t = vr5Var;
                            n17Var2 = n17Var;
                            z3 = true;
                        }
                    } catch (DeadObjectException unused2) {
                        n17Var = n17Var2;
                        z = z4;
                        cuVar = cuVar2;
                        i = i3;
                        l07Var = l07Var2;
                        i37Var.b.I(l07Var);
                        i3 = i + 1;
                        z4 = z;
                        cuVar2 = cuVar;
                        t = vr5Var;
                        n17Var2 = n17Var;
                        z3 = true;
                    } catch (RemoteException e2) {
                        e = e2;
                        n17Var = n17Var2;
                        z = z4;
                        cuVar = cuVar2;
                        i = i3;
                        l07Var = l07Var2;
                        log.h("MediaSessionImpl", "Exception in " + l07Var, e);
                        i3 = i + 1;
                        z4 = z;
                        cuVar2 = cuVar;
                        t = vr5Var;
                        n17Var2 = n17Var;
                        z3 = true;
                    }
                } else {
                    n17Var = n17Var2;
                    z = z4;
                    vr5Var = t;
                    cuVar = cuVar2;
                    i = i3;
                }
            } catch (DeadObjectException unused3) {
                n17Var = n17Var2;
                z = z4;
                vr5Var = t;
            } catch (RemoteException e3) {
                e = e3;
                n17Var = n17Var2;
                z = z4;
                vr5Var = t;
            }
            i3 = i + 1;
            z4 = z;
            cuVar2 = cuVar;
            t = vr5Var;
            n17Var2 = n17Var;
            z3 = true;
        }
        boolean z8 = z3;
        this.a = z8;
        this.b = z8;
    }
}
