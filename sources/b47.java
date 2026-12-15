// default package

import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
        yu5 yu5Var;
        pt ptVar;
        int i;
        a37 a37Var;
        lcc lccVar;
        boolean z2;
        int i2;
        d47 d47Var2 = this.c;
        w57 w57Var = d47Var2.g;
        boolean z3 = true;
        if (message.what != 1) {
            xad.d(message.what, "Invalid message what=");
            return;
        }
        ep8 ep8Var = d47Var2.s;
        d47Var2.t();
        h2c T0 = d47Var2.t.T0();
        d47Var2.t();
        ep8 c = ep8Var.c(T0, d47Var2.t.R0(), d47Var2.s.k);
        d47Var2.s = c;
        boolean z4 = this.a;
        boolean z5 = this.b;
        ep8 b0 = w57Var.b0(c);
        v37 v37Var = w57Var.b;
        ep8 a0 = w57Var.a0(b0);
        lcc lccVar2 = a0.F;
        h2c h2cVar = a0.j;
        yu5 L = v37Var.L();
        pt ptVar2 = (pt) v37Var.c;
        int i3 = 0;
        while (i3 < L.size()) {
            a37 a37Var2 = (a37) L.get(i3);
            try {
                if (v37Var.X(a37Var2)) {
                    v37Var.y0();
                    kv2 kv2Var = (kv2) ptVar2.get(a37Var2);
                    kv2Var.getClass();
                    h2c h2cVar2 = kv2Var.h;
                    v37Var.y0();
                    kv2 kv2Var2 = (kv2) ptVar2.get(a37Var2);
                    kv2Var2.getClass();
                    lcc lccVar3 = kv2Var2.i;
                    boolean z6 = (z4 && h2cVar.equals(h2cVar2)) ? z3 : false;
                    if (z5 && lccVar2.equals(lccVar3)) {
                        lccVar = lccVar3;
                        z2 = z3;
                    } else {
                        lccVar = lccVar3;
                        z2 = false;
                    }
                    e01 Q = v37Var.Q(a37Var2);
                    if (Q == null) {
                        if (!d47Var2.g(a37Var2)) {
                            break;
                        } else {
                            i2 = 0;
                        }
                    } else {
                        i2 = Q.d();
                    }
                    v37Var.y0();
                    v37Var.y0();
                    v37Var.y0();
                    kv2 kv2Var3 = (kv2) ptVar2.get(a37Var2);
                    to8 to8Var = kv2Var3 != null ? kv2Var3.e : null;
                    d47Var2.t();
                    to8 a = w4f.a(to8Var, d47Var2.t.q());
                    yu5Var = L;
                    try {
                        z27 z27Var = a37Var2.e;
                        z27Var.getClass();
                        z = z4;
                        a37Var = a37Var2;
                        boolean z7 = z6;
                        d47Var = d47Var2;
                        ptVar = ptVar2;
                        int i4 = i2;
                        i = i3;
                        try {
                            z27Var.h(i4, a0, a, z7, z2);
                            h2c h2cVar3 = z7 ? h2cVar2 : h2cVar;
                            lcc lccVar4 = z2 ? lccVar : lccVar2;
                            v37Var.y0();
                            kv2 kv2Var4 = (kv2) ptVar.get(a37Var);
                            if (kv2Var4 != null) {
                                kv2Var4.h = h2cVar3;
                                kv2Var4.i = lccVar4;
                            }
                        } catch (DeadObjectException unused) {
                            w57Var.b.g0(a37Var);
                            i3 = i + 1;
                            z4 = z;
                            ptVar2 = ptVar;
                            L = yu5Var;
                            d47Var2 = d47Var;
                            z3 = true;
                        } catch (RemoteException e) {
                            e = e;
                            jqd.g("MediaSessionImpl", "Exception in " + a37Var, e);
                            i3 = i + 1;
                            z4 = z;
                            ptVar2 = ptVar;
                            L = yu5Var;
                            d47Var2 = d47Var;
                            z3 = true;
                        }
                    } catch (DeadObjectException unused2) {
                        d47Var = d47Var2;
                        z = z4;
                        ptVar = ptVar2;
                        i = i3;
                        a37Var = a37Var2;
                        w57Var.b.g0(a37Var);
                        i3 = i + 1;
                        z4 = z;
                        ptVar2 = ptVar;
                        L = yu5Var;
                        d47Var2 = d47Var;
                        z3 = true;
                    } catch (RemoteException e2) {
                        e = e2;
                        d47Var = d47Var2;
                        z = z4;
                        ptVar = ptVar2;
                        i = i3;
                        a37Var = a37Var2;
                        jqd.g("MediaSessionImpl", "Exception in " + a37Var, e);
                        i3 = i + 1;
                        z4 = z;
                        ptVar2 = ptVar;
                        L = yu5Var;
                        d47Var2 = d47Var;
                        z3 = true;
                    }
                } else {
                    d47Var = d47Var2;
                    z = z4;
                    yu5Var = L;
                    ptVar = ptVar2;
                    i = i3;
                }
            } catch (DeadObjectException unused3) {
                d47Var = d47Var2;
                z = z4;
                yu5Var = L;
            } catch (RemoteException e3) {
                e = e3;
                d47Var = d47Var2;
                z = z4;
                yu5Var = L;
            }
            i3 = i + 1;
            z4 = z;
            ptVar2 = ptVar;
            L = yu5Var;
            d47Var2 = d47Var;
            z3 = true;
        }
        boolean z8 = z3;
        this.a = z8;
        this.b = z8;
    }
}
