// default package

import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class g57 extends Handler {
    public boolean a;
    public boolean b;
    public final /* synthetic */ i57 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g57(i57 i57Var, Looper looper) {
        super(looper);
        this.c = i57Var;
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
        i57 i57Var;
        boolean z;
        lv5 lv5Var;
        pt ptVar;
        int i;
        g47 g47Var;
        dfc dfcVar;
        boolean z2;
        int i2;
        i57 i57Var2 = this.c;
        c77 c77Var = i57Var2.g;
        boolean z3 = true;
        if (message.what != 1) {
            hed.d(message.what, "Invalid message what=");
            return;
        }
        xq8 xq8Var = i57Var2.s;
        i57Var2.t();
        y4c T0 = i57Var2.t.T0();
        i57Var2.t();
        xq8 c = xq8Var.c(T0, i57Var2.t.R0(), i57Var2.s.k);
        i57Var2.s = c;
        boolean z4 = this.a;
        boolean z5 = this.b;
        xq8 b0 = c77Var.b0(c);
        b57 b57Var = c77Var.b;
        xq8 a0 = c77Var.a0(b0);
        dfc dfcVar2 = a0.F;
        y4c y4cVar = a0.j;
        lv5 M = b57Var.M();
        pt ptVar2 = (pt) b57Var.c;
        int i3 = 0;
        while (i3 < M.size()) {
            g47 g47Var2 = (g47) M.get(i3);
            try {
                if (b57Var.Z(g47Var2)) {
                    b57Var.C0();
                    iv2 iv2Var = (iv2) ptVar2.get(g47Var2);
                    iv2Var.getClass();
                    y4c y4cVar2 = iv2Var.h;
                    b57Var.C0();
                    iv2 iv2Var2 = (iv2) ptVar2.get(g47Var2);
                    iv2Var2.getClass();
                    dfc dfcVar3 = iv2Var2.i;
                    boolean z6 = (z4 && y4cVar.equals(y4cVar2)) ? z3 : false;
                    if (z5 && dfcVar2.equals(dfcVar3)) {
                        dfcVar = dfcVar3;
                        z2 = z3;
                    } else {
                        dfcVar = dfcVar3;
                        z2 = false;
                    }
                    a01 S = b57Var.S(g47Var2);
                    if (S == null) {
                        if (!i57Var2.g(g47Var2)) {
                            break;
                        } else {
                            i2 = 0;
                        }
                    } else {
                        i2 = S.d();
                    }
                    b57Var.C0();
                    b57Var.C0();
                    b57Var.C0();
                    iv2 iv2Var3 = (iv2) ptVar2.get(g47Var2);
                    mq8 mq8Var = iv2Var3 != null ? iv2Var3.e : null;
                    i57Var2.t();
                    mq8 a = e8f.a(mq8Var, i57Var2.t.q());
                    lv5Var = M;
                    try {
                        f47 f47Var = g47Var2.e;
                        f47Var.getClass();
                        z = z4;
                        g47Var = g47Var2;
                        boolean z7 = z6;
                        i57Var = i57Var2;
                        ptVar = ptVar2;
                        int i4 = i2;
                        i = i3;
                        try {
                            f47Var.h(i4, a0, a, z7, z2);
                            y4c y4cVar3 = z7 ? y4cVar2 : y4cVar;
                            dfc dfcVar4 = z2 ? dfcVar : dfcVar2;
                            b57Var.C0();
                            iv2 iv2Var4 = (iv2) ptVar.get(g47Var);
                            if (iv2Var4 != null) {
                                iv2Var4.h = y4cVar3;
                                iv2Var4.i = dfcVar4;
                            }
                        } catch (DeadObjectException unused) {
                            c77Var.b.i0(g47Var);
                            i3 = i + 1;
                            z4 = z;
                            ptVar2 = ptVar;
                            M = lv5Var;
                            i57Var2 = i57Var;
                            z3 = true;
                        } catch (RemoteException e) {
                            e = e;
                            rtd.g("MediaSessionImpl", "Exception in " + g47Var, e);
                            i3 = i + 1;
                            z4 = z;
                            ptVar2 = ptVar;
                            M = lv5Var;
                            i57Var2 = i57Var;
                            z3 = true;
                        }
                    } catch (DeadObjectException unused2) {
                        i57Var = i57Var2;
                        z = z4;
                        ptVar = ptVar2;
                        i = i3;
                        g47Var = g47Var2;
                        c77Var.b.i0(g47Var);
                        i3 = i + 1;
                        z4 = z;
                        ptVar2 = ptVar;
                        M = lv5Var;
                        i57Var2 = i57Var;
                        z3 = true;
                    } catch (RemoteException e2) {
                        e = e2;
                        i57Var = i57Var2;
                        z = z4;
                        ptVar = ptVar2;
                        i = i3;
                        g47Var = g47Var2;
                        rtd.g("MediaSessionImpl", "Exception in " + g47Var, e);
                        i3 = i + 1;
                        z4 = z;
                        ptVar2 = ptVar;
                        M = lv5Var;
                        i57Var2 = i57Var;
                        z3 = true;
                    }
                } else {
                    i57Var = i57Var2;
                    z = z4;
                    lv5Var = M;
                    ptVar = ptVar2;
                    i = i3;
                }
            } catch (DeadObjectException unused3) {
                i57Var = i57Var2;
                z = z4;
                lv5Var = M;
            } catch (RemoteException e3) {
                e = e3;
                i57Var = i57Var2;
                z = z4;
                lv5Var = M;
            }
            i3 = i + 1;
            z4 = z;
            ptVar2 = ptVar;
            M = lv5Var;
            i57Var2 = i57Var;
            z3 = true;
        }
        boolean z8 = z3;
        this.a = z8;
        this.b = z8;
    }
}
