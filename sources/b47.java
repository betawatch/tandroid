// default package

import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class b47 extends Handler {
    public boolean a;
    public boolean b;
    public final /* synthetic */ d47 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b47(d47 d47Var, Looper looper) {
        super(looper);
        this.c = d47Var;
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
        d47 d47Var;
        boolean z;
        dv5 dv5Var;
        bu buVar;
        int i;
        c37 c37Var;
        ixe ixeVar;
        boolean z2;
        int i2;
        d47 d47Var2 = this.c;
        x57 x57Var = d47Var2.g;
        boolean z3 = true;
        if (message.what != 1) {
            i1g.f(message.what, "Invalid message what=");
            return;
        }
        wo8 wo8Var = d47Var2.s;
        d47Var2.t();
        cne T0 = d47Var2.t.T0();
        d47Var2.t();
        wo8 c = wo8Var.c(T0, d47Var2.t.R0(), d47Var2.s.k);
        d47Var2.s = c;
        boolean z4 = this.a;
        boolean z5 = this.b;
        wo8 b0 = x57Var.b0(c);
        bl2 bl2Var = x57Var.b;
        wo8 a0 = x57Var.a0(b0);
        ixe ixeVar2 = a0.F;
        cne cneVar = a0.j;
        dv5 t = bl2Var.t();
        bu buVar2 = (bu) bl2Var.c;
        int i3 = 0;
        while (i3 < t.size()) {
            c37 c37Var2 = (c37) t.get(i3);
            try {
                if (bl2Var.B(c37Var2)) {
                    bl2Var.K();
                    tu2 tu2Var = (tu2) buVar2.get(c37Var2);
                    tu2Var.getClass();
                    cne cneVar2 = tu2Var.h;
                    bl2Var.K();
                    tu2 tu2Var2 = (tu2) buVar2.get(c37Var2);
                    tu2Var2.getClass();
                    ixe ixeVar3 = tu2Var2.i;
                    boolean z6 = (z4 && cneVar.equals(cneVar2)) ? z3 : false;
                    if (z5 && ixeVar2.equals(ixeVar3)) {
                        ixeVar = ixeVar3;
                        z2 = z3;
                    } else {
                        ixeVar = ixeVar3;
                        z2 = false;
                    }
                    l01 x = bl2Var.x(c37Var2);
                    if (x == null) {
                        if (!d47Var2.g(c37Var2)) {
                            break;
                        } else {
                            i2 = 0;
                        }
                    } else {
                        i2 = x.l();
                    }
                    bl2Var.K();
                    bl2Var.K();
                    bl2Var.K();
                    tu2 tu2Var3 = (tu2) buVar2.get(c37Var2);
                    lo8 lo8Var = tu2Var3 != null ? tu2Var3.e : null;
                    d47Var2.t();
                    lo8 a = dsh.a(lo8Var, d47Var2.t.q());
                    dv5Var = t;
                    try {
                        b37 b37Var = c37Var2.e;
                        b37Var.getClass();
                        z = z4;
                        c37Var = c37Var2;
                        boolean z7 = z6;
                        d47Var = d47Var2;
                        buVar = buVar2;
                        int i4 = i2;
                        i = i3;
                        try {
                            b37Var.n(i4, a0, a, z7, z2);
                            cne cneVar3 = z7 ? cneVar2 : cneVar;
                            ixe ixeVar4 = z2 ? ixeVar : ixeVar2;
                            bl2Var.K();
                            tu2 tu2Var4 = (tu2) buVar.get(c37Var);
                            if (tu2Var4 != null) {
                                tu2Var4.h = cneVar3;
                                tu2Var4.i = ixeVar4;
                            }
                        } catch (DeadObjectException unused) {
                            x57Var.b.H(c37Var);
                            i3 = i + 1;
                            z4 = z;
                            buVar2 = buVar;
                            t = dv5Var;
                            d47Var2 = d47Var;
                            z3 = true;
                        } catch (RemoteException e) {
                            e = e;
                            cdg.h("MediaSessionImpl", "Exception in " + c37Var, e);
                            i3 = i + 1;
                            z4 = z;
                            buVar2 = buVar;
                            t = dv5Var;
                            d47Var2 = d47Var;
                            z3 = true;
                        }
                    } catch (DeadObjectException unused2) {
                        d47Var = d47Var2;
                        z = z4;
                        buVar = buVar2;
                        i = i3;
                        c37Var = c37Var2;
                        x57Var.b.H(c37Var);
                        i3 = i + 1;
                        z4 = z;
                        buVar2 = buVar;
                        t = dv5Var;
                        d47Var2 = d47Var;
                        z3 = true;
                    } catch (RemoteException e2) {
                        e = e2;
                        d47Var = d47Var2;
                        z = z4;
                        buVar = buVar2;
                        i = i3;
                        c37Var = c37Var2;
                        cdg.h("MediaSessionImpl", "Exception in " + c37Var, e);
                        i3 = i + 1;
                        z4 = z;
                        buVar2 = buVar;
                        t = dv5Var;
                        d47Var2 = d47Var;
                        z3 = true;
                    }
                } else {
                    d47Var = d47Var2;
                    z = z4;
                    dv5Var = t;
                    buVar = buVar2;
                    i = i3;
                }
            } catch (DeadObjectException unused3) {
                d47Var = d47Var2;
                z = z4;
                dv5Var = t;
            } catch (RemoteException e3) {
                e = e3;
                d47Var = d47Var2;
                z = z4;
                dv5Var = t;
            }
            i3 = i + 1;
            z4 = z;
            buVar2 = buVar;
            t = dv5Var;
            d47Var2 = d47Var;
            z3 = true;
        }
        boolean z8 = z3;
        this.a = z8;
        this.b = z8;
    }
}
