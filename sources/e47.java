// default package

import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class e47 extends Handler {
    public boolean a;
    public boolean b;
    public final /* synthetic */ g47 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e47(g47 g47Var, Looper looper) {
        super(looper);
        this.c = g47Var;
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
        g47 g47Var;
        boolean z;
        bv5 bv5Var;
        pt ptVar;
        int i;
        d37 d37Var;
        pcc pccVar;
        boolean z2;
        int i2;
        g47 g47Var2 = this.c;
        z57 z57Var = g47Var2.g;
        boolean z3 = true;
        if (message.what != 1) {
            bbd.d(message.what, "Invalid message what=");
            return;
        }
        hp8 hp8Var = g47Var2.s;
        g47Var2.t();
        l2c T0 = g47Var2.t.T0();
        g47Var2.t();
        hp8 c = hp8Var.c(T0, g47Var2.t.R0(), g47Var2.s.k);
        g47Var2.s = c;
        boolean z4 = this.a;
        boolean z5 = this.b;
        hp8 b0 = z57Var.b0(c);
        y37 y37Var = z57Var.b;
        hp8 a0 = z57Var.a0(b0);
        pcc pccVar2 = a0.F;
        l2c l2cVar = a0.j;
        bv5 L = y37Var.L();
        pt ptVar2 = (pt) y37Var.c;
        int i3 = 0;
        while (i3 < L.size()) {
            d37 d37Var2 = (d37) L.get(i3);
            try {
                if (y37Var.X(d37Var2)) {
                    y37Var.y0();
                    kv2 kv2Var = (kv2) ptVar2.get(d37Var2);
                    kv2Var.getClass();
                    l2c l2cVar2 = kv2Var.h;
                    y37Var.y0();
                    kv2 kv2Var2 = (kv2) ptVar2.get(d37Var2);
                    kv2Var2.getClass();
                    pcc pccVar3 = kv2Var2.i;
                    boolean z6 = (z4 && l2cVar.equals(l2cVar2)) ? z3 : false;
                    if (z5 && pccVar2.equals(pccVar3)) {
                        pccVar = pccVar3;
                        z2 = z3;
                    } else {
                        pccVar = pccVar3;
                        z2 = false;
                    }
                    e01 Q = y37Var.Q(d37Var2);
                    if (Q == null) {
                        if (!g47Var2.g(d37Var2)) {
                            break;
                        } else {
                            i2 = 0;
                        }
                    } else {
                        i2 = Q.d();
                    }
                    y37Var.y0();
                    y37Var.y0();
                    y37Var.y0();
                    kv2 kv2Var3 = (kv2) ptVar2.get(d37Var2);
                    wo8 wo8Var = kv2Var3 != null ? kv2Var3.e : null;
                    g47Var2.t();
                    wo8 a = a5f.a(wo8Var, g47Var2.t.q());
                    bv5Var = L;
                    try {
                        c37 c37Var = d37Var2.e;
                        c37Var.getClass();
                        z = z4;
                        d37Var = d37Var2;
                        boolean z7 = z6;
                        g47Var = g47Var2;
                        ptVar = ptVar2;
                        int i4 = i2;
                        i = i3;
                        try {
                            c37Var.h(i4, a0, a, z7, z2);
                            l2c l2cVar3 = z7 ? l2cVar2 : l2cVar;
                            pcc pccVar4 = z2 ? pccVar : pccVar2;
                            y37Var.y0();
                            kv2 kv2Var4 = (kv2) ptVar.get(d37Var);
                            if (kv2Var4 != null) {
                                kv2Var4.h = l2cVar3;
                                kv2Var4.i = pccVar4;
                            }
                        } catch (DeadObjectException unused) {
                            z57Var.b.g0(d37Var);
                            i3 = i + 1;
                            z4 = z;
                            ptVar2 = ptVar;
                            L = bv5Var;
                            g47Var2 = g47Var;
                            z3 = true;
                        } catch (RemoteException e) {
                            e = e;
                            nqd.g("MediaSessionImpl", "Exception in " + d37Var, e);
                            i3 = i + 1;
                            z4 = z;
                            ptVar2 = ptVar;
                            L = bv5Var;
                            g47Var2 = g47Var;
                            z3 = true;
                        }
                    } catch (DeadObjectException unused2) {
                        g47Var = g47Var2;
                        z = z4;
                        ptVar = ptVar2;
                        i = i3;
                        d37Var = d37Var2;
                        z57Var.b.g0(d37Var);
                        i3 = i + 1;
                        z4 = z;
                        ptVar2 = ptVar;
                        L = bv5Var;
                        g47Var2 = g47Var;
                        z3 = true;
                    } catch (RemoteException e2) {
                        e = e2;
                        g47Var = g47Var2;
                        z = z4;
                        ptVar = ptVar2;
                        i = i3;
                        d37Var = d37Var2;
                        nqd.g("MediaSessionImpl", "Exception in " + d37Var, e);
                        i3 = i + 1;
                        z4 = z;
                        ptVar2 = ptVar;
                        L = bv5Var;
                        g47Var2 = g47Var;
                        z3 = true;
                    }
                } else {
                    g47Var = g47Var2;
                    z = z4;
                    bv5Var = L;
                    ptVar = ptVar2;
                    i = i3;
                }
            } catch (DeadObjectException unused3) {
                g47Var = g47Var2;
                z = z4;
                bv5Var = L;
            } catch (RemoteException e3) {
                e = e3;
                g47Var = g47Var2;
                z = z4;
                bv5Var = L;
            }
            i3 = i + 1;
            z4 = z;
            ptVar2 = ptVar;
            L = bv5Var;
            g47Var2 = g47Var;
            z3 = true;
        }
        boolean z8 = z3;
        this.a = z8;
        this.b = z8;
    }
}
