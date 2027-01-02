// default package

import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ez6 extends Handler {
    public boolean a;
    public boolean b;
    public final /* synthetic */ gz6 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ez6(gz6 gz6Var, Looper looper) {
        super(looper);
        this.c = gz6Var;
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
        gz6 gz6Var;
        boolean z;
        xp5 xp5Var;
        cu cuVar;
        int i;
        ey6 ey6Var;
        w8f w8fVar;
        boolean z2;
        int i2;
        gz6 gz6Var2 = this.c;
        a17 a17Var = gz6Var2.g;
        boolean z3 = true;
        if (message.what != 1) {
            tag.g(message.what, "Invalid message what=");
            return;
        }
        aj8 aj8Var = gz6Var2.s;
        gz6Var2.t();
        dze T0 = gz6Var2.t.T0();
        gz6Var2.t();
        aj8 c = aj8Var.c(T0, gz6Var2.t.R0(), gz6Var2.s.k);
        gz6Var2.s = c;
        boolean z4 = this.a;
        boolean z5 = this.b;
        aj8 b0 = a17Var.b0(c);
        qg2 qg2Var = a17Var.b;
        aj8 a0 = a17Var.a0(b0);
        w8f w8fVar2 = a0.F;
        dze dzeVar = a0.j;
        xp5 s = qg2Var.s();
        cu cuVar2 = (cu) qg2Var.c;
        int i3 = 0;
        while (i3 < s.size()) {
            ey6 ey6Var2 = (ey6) s.get(i3);
            try {
                if (qg2Var.A(ey6Var2)) {
                    qg2Var.P();
                    is2 is2Var = (is2) cuVar2.get(ey6Var2);
                    is2Var.getClass();
                    dze dzeVar2 = is2Var.h;
                    qg2Var.P();
                    is2 is2Var2 = (is2) cuVar2.get(ey6Var2);
                    is2Var2.getClass();
                    w8f w8fVar3 = is2Var2.i;
                    boolean z6 = (z4 && dzeVar.equals(dzeVar2)) ? z3 : false;
                    if (z5 && w8fVar2.equals(w8fVar3)) {
                        w8fVar = w8fVar3;
                        z2 = z3;
                    } else {
                        w8fVar = w8fVar3;
                        z2 = false;
                    }
                    vz0 w = qg2Var.w(ey6Var2);
                    if (w == null) {
                        if (!gz6Var2.g(ey6Var2)) {
                            break;
                        } else {
                            i2 = 0;
                        }
                    } else {
                        i2 = w.l();
                    }
                    qg2Var.P();
                    qg2Var.P();
                    qg2Var.P();
                    is2 is2Var3 = (is2) cuVar2.get(ey6Var2);
                    pi8 pi8Var = is2Var3 != null ? is2Var3.e : null;
                    gz6Var2.t();
                    pi8 a = c4i.a(pi8Var, gz6Var2.t.q());
                    xp5Var = s;
                    try {
                        dy6 dy6Var = ey6Var2.e;
                        dy6Var.getClass();
                        z = z4;
                        ey6Var = ey6Var2;
                        boolean z7 = z6;
                        gz6Var = gz6Var2;
                        cuVar = cuVar2;
                        int i4 = i2;
                        i = i3;
                        try {
                            dy6Var.j(i4, a0, a, z7, z2);
                            dze dzeVar3 = z7 ? dzeVar2 : dzeVar;
                            w8f w8fVar4 = z2 ? w8fVar : w8fVar2;
                            qg2Var.P();
                            is2 is2Var4 = (is2) cuVar.get(ey6Var);
                            if (is2Var4 != null) {
                                is2Var4.h = dzeVar3;
                                is2Var4.i = w8fVar4;
                            }
                        } catch (DeadObjectException unused) {
                            a17Var.b.I(ey6Var);
                            i3 = i + 1;
                            z4 = z;
                            cuVar2 = cuVar;
                            s = xp5Var;
                            gz6Var2 = gz6Var;
                            z3 = true;
                        } catch (RemoteException e) {
                            e = e;
                            dog.h("MediaSessionImpl", "Exception in " + ey6Var, e);
                            i3 = i + 1;
                            z4 = z;
                            cuVar2 = cuVar;
                            s = xp5Var;
                            gz6Var2 = gz6Var;
                            z3 = true;
                        }
                    } catch (DeadObjectException unused2) {
                        gz6Var = gz6Var2;
                        z = z4;
                        cuVar = cuVar2;
                        i = i3;
                        ey6Var = ey6Var2;
                        a17Var.b.I(ey6Var);
                        i3 = i + 1;
                        z4 = z;
                        cuVar2 = cuVar;
                        s = xp5Var;
                        gz6Var2 = gz6Var;
                        z3 = true;
                    } catch (RemoteException e2) {
                        e = e2;
                        gz6Var = gz6Var2;
                        z = z4;
                        cuVar = cuVar2;
                        i = i3;
                        ey6Var = ey6Var2;
                        dog.h("MediaSessionImpl", "Exception in " + ey6Var, e);
                        i3 = i + 1;
                        z4 = z;
                        cuVar2 = cuVar;
                        s = xp5Var;
                        gz6Var2 = gz6Var;
                        z3 = true;
                    }
                } else {
                    gz6Var = gz6Var2;
                    z = z4;
                    xp5Var = s;
                    cuVar = cuVar2;
                    i = i3;
                }
            } catch (DeadObjectException unused3) {
                gz6Var = gz6Var2;
                z = z4;
                xp5Var = s;
            } catch (RemoteException e3) {
                e = e3;
                gz6Var = gz6Var2;
                z = z4;
                xp5Var = s;
            }
            i3 = i + 1;
            z4 = z;
            cuVar2 = cuVar;
            s = xp5Var;
            gz6Var2 = gz6Var;
            z3 = true;
        }
        boolean z8 = z3;
        this.a = z8;
        this.b = z8;
    }
}
