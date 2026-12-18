// default package

import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class u97 extends Handler {
    public boolean a;
    public boolean b;
    public final /* synthetic */ w97 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u97(w97 w97Var, Looper looper) {
        super(looper);
        this.c = w97Var;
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
        w97 w97Var;
        boolean z;
        uz5 uz5Var;
        rt rtVar;
        int i;
        v87 v87Var;
        ykc ykcVar;
        boolean z2;
        int i2;
        w97 w97Var2 = this.c;
        pb7 pb7Var = w97Var2.g;
        boolean z3 = true;
        if (message.what != 1) {
            hpd.f(message.what, "Invalid message what=");
            return;
        }
        yv8 yv8Var = w97Var2.s;
        w97Var2.t();
        uac T0 = w97Var2.t.T0();
        w97Var2.t();
        yv8 c = yv8Var.c(T0, w97Var2.t.R0(), w97Var2.s.k);
        w97Var2.s = c;
        boolean z4 = this.a;
        boolean z5 = this.b;
        yv8 b0 = pb7Var.b0(c);
        p97 p97Var = pb7Var.b;
        yv8 a0 = pb7Var.a0(b0);
        ykc ykcVar2 = a0.F;
        uac uacVar = a0.j;
        uz5 P = p97Var.P();
        rt rtVar2 = (rt) p97Var.c;
        int i3 = 0;
        while (i3 < P.size()) {
            v87 v87Var2 = (v87) P.get(i3);
            try {
                if (p97Var.b0(v87Var2)) {
                    p97Var.H0();
                    qw2 qw2Var = (qw2) rtVar2.get(v87Var2);
                    qw2Var.getClass();
                    uac uacVar2 = qw2Var.h;
                    p97Var.H0();
                    qw2 qw2Var2 = (qw2) rtVar2.get(v87Var2);
                    qw2Var2.getClass();
                    ykc ykcVar3 = qw2Var2.i;
                    boolean z6 = (z4 && uacVar.equals(uacVar2)) ? z3 : false;
                    if (z5 && ykcVar2.equals(ykcVar3)) {
                        ykcVar = ykcVar3;
                        z2 = z3;
                    } else {
                        ykcVar = ykcVar3;
                        z2 = false;
                    }
                    s01 V = p97Var.V(v87Var2);
                    if (V == null) {
                        if (!w97Var2.g(v87Var2)) {
                            break;
                        } else {
                            i2 = 0;
                        }
                    } else {
                        i2 = V.d();
                    }
                    p97Var.H0();
                    p97Var.H0();
                    p97Var.H0();
                    qw2 qw2Var3 = (qw2) rtVar2.get(v87Var2);
                    nv8 nv8Var = qw2Var3 != null ? qw2Var3.e : null;
                    w97Var2.t();
                    nv8 a = rff.a(nv8Var, w97Var2.t.q());
                    uz5Var = P;
                    try {
                        u87 u87Var = v87Var2.e;
                        u87Var.getClass();
                        z = z4;
                        v87Var = v87Var2;
                        boolean z7 = z6;
                        w97Var = w97Var2;
                        rtVar = rtVar2;
                        int i4 = i2;
                        i = i3;
                        try {
                            u87Var.i(i4, a0, a, z7, z2);
                            uac uacVar3 = z7 ? uacVar2 : uacVar;
                            ykc ykcVar4 = z2 ? ykcVar : ykcVar2;
                            p97Var.H0();
                            qw2 qw2Var4 = (qw2) rtVar.get(v87Var);
                            if (qw2Var4 != null) {
                                qw2Var4.h = uacVar3;
                                qw2Var4.i = ykcVar4;
                            }
                        } catch (DeadObjectException unused) {
                            pb7Var.b.k0(v87Var);
                            i3 = i + 1;
                            z4 = z;
                            rtVar2 = rtVar;
                            P = uz5Var;
                            w97Var2 = w97Var;
                            z3 = true;
                        } catch (RemoteException e) {
                            e = e;
                            v0e.h("MediaSessionImpl", "Exception in " + v87Var, e);
                            i3 = i + 1;
                            z4 = z;
                            rtVar2 = rtVar;
                            P = uz5Var;
                            w97Var2 = w97Var;
                            z3 = true;
                        }
                    } catch (DeadObjectException unused2) {
                        w97Var = w97Var2;
                        z = z4;
                        rtVar = rtVar2;
                        i = i3;
                        v87Var = v87Var2;
                        pb7Var.b.k0(v87Var);
                        i3 = i + 1;
                        z4 = z;
                        rtVar2 = rtVar;
                        P = uz5Var;
                        w97Var2 = w97Var;
                        z3 = true;
                    } catch (RemoteException e2) {
                        e = e2;
                        w97Var = w97Var2;
                        z = z4;
                        rtVar = rtVar2;
                        i = i3;
                        v87Var = v87Var2;
                        v0e.h("MediaSessionImpl", "Exception in " + v87Var, e);
                        i3 = i + 1;
                        z4 = z;
                        rtVar2 = rtVar;
                        P = uz5Var;
                        w97Var2 = w97Var;
                        z3 = true;
                    }
                } else {
                    w97Var = w97Var2;
                    z = z4;
                    uz5Var = P;
                    rtVar = rtVar2;
                    i = i3;
                }
            } catch (DeadObjectException unused3) {
                w97Var = w97Var2;
                z = z4;
                uz5Var = P;
            } catch (RemoteException e3) {
                e = e3;
                w97Var = w97Var2;
                z = z4;
                uz5Var = P;
            }
            i3 = i + 1;
            z4 = z;
            rtVar2 = rtVar;
            P = uz5Var;
            w97Var2 = w97Var;
            z3 = true;
        }
        boolean z8 = z3;
        this.a = z8;
        this.b = z8;
    }
}
