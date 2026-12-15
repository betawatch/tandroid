// default package

import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class c47 extends Handler {
    public boolean a;
    public boolean b;
    public final /* synthetic */ e47 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c47(e47 e47Var, Looper looper) {
        super(looper);
        this.c = e47Var;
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
        e47 e47Var;
        boolean z;
        zu5 zu5Var;
        pt ptVar;
        int i;
        b37 b37Var;
        ncc nccVar;
        boolean z2;
        int i2;
        e47 e47Var2 = this.c;
        x57 x57Var = e47Var2.g;
        boolean z3 = true;
        if (message.what != 1) {
            zad.d(message.what, "Invalid message what=");
            return;
        }
        fp8 fp8Var = e47Var2.s;
        e47Var2.t();
        j2c T0 = e47Var2.t.T0();
        e47Var2.t();
        fp8 c = fp8Var.c(T0, e47Var2.t.R0(), e47Var2.s.k);
        e47Var2.s = c;
        boolean z4 = this.a;
        boolean z5 = this.b;
        fp8 b0 = x57Var.b0(c);
        w37 w37Var = x57Var.b;
        fp8 a0 = x57Var.a0(b0);
        ncc nccVar2 = a0.F;
        j2c j2cVar = a0.j;
        zu5 L = w37Var.L();
        pt ptVar2 = (pt) w37Var.c;
        int i3 = 0;
        while (i3 < L.size()) {
            b37 b37Var2 = (b37) L.get(i3);
            try {
                if (w37Var.X(b37Var2)) {
                    w37Var.y0();
                    kv2 kv2Var = (kv2) ptVar2.get(b37Var2);
                    kv2Var.getClass();
                    j2c j2cVar2 = kv2Var.h;
                    w37Var.y0();
                    kv2 kv2Var2 = (kv2) ptVar2.get(b37Var2);
                    kv2Var2.getClass();
                    ncc nccVar3 = kv2Var2.i;
                    boolean z6 = (z4 && j2cVar.equals(j2cVar2)) ? z3 : false;
                    if (z5 && nccVar2.equals(nccVar3)) {
                        nccVar = nccVar3;
                        z2 = z3;
                    } else {
                        nccVar = nccVar3;
                        z2 = false;
                    }
                    e01 Q = w37Var.Q(b37Var2);
                    if (Q == null) {
                        if (!e47Var2.g(b37Var2)) {
                            break;
                        } else {
                            i2 = 0;
                        }
                    } else {
                        i2 = Q.d();
                    }
                    w37Var.y0();
                    w37Var.y0();
                    w37Var.y0();
                    kv2 kv2Var3 = (kv2) ptVar2.get(b37Var2);
                    uo8 uo8Var = kv2Var3 != null ? kv2Var3.e : null;
                    e47Var2.t();
                    uo8 a = y4f.a(uo8Var, e47Var2.t.q());
                    zu5Var = L;
                    try {
                        a37 a37Var = b37Var2.e;
                        a37Var.getClass();
                        z = z4;
                        b37Var = b37Var2;
                        boolean z7 = z6;
                        e47Var = e47Var2;
                        ptVar = ptVar2;
                        int i4 = i2;
                        i = i3;
                        try {
                            a37Var.h(i4, a0, a, z7, z2);
                            j2c j2cVar3 = z7 ? j2cVar2 : j2cVar;
                            ncc nccVar4 = z2 ? nccVar : nccVar2;
                            w37Var.y0();
                            kv2 kv2Var4 = (kv2) ptVar.get(b37Var);
                            if (kv2Var4 != null) {
                                kv2Var4.h = j2cVar3;
                                kv2Var4.i = nccVar4;
                            }
                        } catch (DeadObjectException unused) {
                            x57Var.b.g0(b37Var);
                            i3 = i + 1;
                            z4 = z;
                            ptVar2 = ptVar;
                            L = zu5Var;
                            e47Var2 = e47Var;
                            z3 = true;
                        } catch (RemoteException e) {
                            e = e;
                            lqd.g("MediaSessionImpl", "Exception in " + b37Var, e);
                            i3 = i + 1;
                            z4 = z;
                            ptVar2 = ptVar;
                            L = zu5Var;
                            e47Var2 = e47Var;
                            z3 = true;
                        }
                    } catch (DeadObjectException unused2) {
                        e47Var = e47Var2;
                        z = z4;
                        ptVar = ptVar2;
                        i = i3;
                        b37Var = b37Var2;
                        x57Var.b.g0(b37Var);
                        i3 = i + 1;
                        z4 = z;
                        ptVar2 = ptVar;
                        L = zu5Var;
                        e47Var2 = e47Var;
                        z3 = true;
                    } catch (RemoteException e2) {
                        e = e2;
                        e47Var = e47Var2;
                        z = z4;
                        ptVar = ptVar2;
                        i = i3;
                        b37Var = b37Var2;
                        lqd.g("MediaSessionImpl", "Exception in " + b37Var, e);
                        i3 = i + 1;
                        z4 = z;
                        ptVar2 = ptVar;
                        L = zu5Var;
                        e47Var2 = e47Var;
                        z3 = true;
                    }
                } else {
                    e47Var = e47Var2;
                    z = z4;
                    zu5Var = L;
                    ptVar = ptVar2;
                    i = i3;
                }
            } catch (DeadObjectException unused3) {
                e47Var = e47Var2;
                z = z4;
                zu5Var = L;
            } catch (RemoteException e3) {
                e = e3;
                e47Var = e47Var2;
                z = z4;
                zu5Var = L;
            }
            i3 = i + 1;
            z4 = z;
            ptVar2 = ptVar;
            L = zu5Var;
            e47Var2 = e47Var;
            z3 = true;
        }
        boolean z8 = z3;
        this.a = z8;
        this.b = z8;
    }
}
