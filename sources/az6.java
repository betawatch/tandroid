// default package

import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class az6 extends Handler {
    public boolean a;
    public boolean b;
    public final /* synthetic */ cz6 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public az6(cz6 cz6Var, Looper looper) {
        super(looper);
        this.c = cz6Var;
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
        cz6 cz6Var;
        boolean z;
        op5 op5Var;
        ps psVar;
        int i;
        by6 by6Var;
        w4c w4cVar;
        boolean z2;
        int i2;
        cz6 cz6Var2 = this.c;
        w07 w07Var = cz6Var2.g;
        boolean z3 = true;
        if (message.what != 1) {
            m6d.e(message.what, "Invalid message what=");
            return;
        }
        mi8 mi8Var = cz6Var2.s;
        cz6Var2.t();
        qub T0 = cz6Var2.t.T0();
        cz6Var2.t();
        mi8 c = mi8Var.c(T0, cz6Var2.t.R0(), cz6Var2.s.k);
        cz6Var2.s = c;
        boolean z4 = this.a;
        boolean z5 = this.b;
        mi8 b0 = w07Var.b0(c);
        vy6 vy6Var = w07Var.b;
        mi8 a0 = w07Var.a0(b0);
        w4c w4cVar2 = a0.F;
        qub qubVar = a0.j;
        op5 L = vy6Var.L();
        ps psVar2 = (ps) vy6Var.c;
        int i3 = 0;
        while (i3 < L.size()) {
            by6 by6Var2 = (by6) L.get(i3);
            try {
                if (vy6Var.Y(by6Var2)) {
                    vy6Var.D0();
                    dt2 dt2Var = (dt2) psVar2.get(by6Var2);
                    dt2Var.getClass();
                    qub qubVar2 = dt2Var.h;
                    vy6Var.D0();
                    dt2 dt2Var2 = (dt2) psVar2.get(by6Var2);
                    dt2Var2.getClass();
                    w4c w4cVar3 = dt2Var2.i;
                    boolean z6 = (z4 && qubVar.equals(qubVar2)) ? z3 : false;
                    if (z5 && w4cVar2.equals(w4cVar3)) {
                        w4cVar = w4cVar3;
                        z2 = z3;
                    } else {
                        w4cVar = w4cVar3;
                        z2 = false;
                    }
                    wy0 Q = vy6Var.Q(by6Var2);
                    if (Q == null) {
                        if (!cz6Var2.g(by6Var2)) {
                            break;
                        } else {
                            i2 = 0;
                        }
                    } else {
                        i2 = Q.d();
                    }
                    vy6Var.D0();
                    vy6Var.D0();
                    vy6Var.D0();
                    dt2 dt2Var3 = (dt2) psVar2.get(by6Var2);
                    bi8 bi8Var = dt2Var3 != null ? dt2Var3.e : null;
                    cz6Var2.t();
                    bi8 a = lwe.a(bi8Var, cz6Var2.t.q());
                    op5Var = L;
                    try {
                        ay6 ay6Var = by6Var2.e;
                        ay6Var.getClass();
                        z = z4;
                        by6Var = by6Var2;
                        boolean z7 = z6;
                        cz6Var = cz6Var2;
                        psVar = psVar2;
                        int i4 = i2;
                        i = i3;
                        try {
                            ay6Var.h(i4, a0, a, z7, z2);
                            qub qubVar3 = z7 ? qubVar2 : qubVar;
                            w4c w4cVar4 = z2 ? w4cVar : w4cVar2;
                            vy6Var.D0();
                            dt2 dt2Var4 = (dt2) psVar.get(by6Var);
                            if (dt2Var4 != null) {
                                dt2Var4.h = qubVar3;
                                dt2Var4.i = w4cVar4;
                            }
                        } catch (DeadObjectException unused) {
                            w07Var.b.k0(by6Var);
                            i3 = i + 1;
                            z4 = z;
                            psVar2 = psVar;
                            L = op5Var;
                            cz6Var2 = cz6Var;
                            z3 = true;
                        } catch (RemoteException e) {
                            e = e;
                            bid.g("MediaSessionImpl", "Exception in " + by6Var, e);
                            i3 = i + 1;
                            z4 = z;
                            psVar2 = psVar;
                            L = op5Var;
                            cz6Var2 = cz6Var;
                            z3 = true;
                        }
                    } catch (DeadObjectException unused2) {
                        cz6Var = cz6Var2;
                        z = z4;
                        psVar = psVar2;
                        i = i3;
                        by6Var = by6Var2;
                        w07Var.b.k0(by6Var);
                        i3 = i + 1;
                        z4 = z;
                        psVar2 = psVar;
                        L = op5Var;
                        cz6Var2 = cz6Var;
                        z3 = true;
                    } catch (RemoteException e2) {
                        e = e2;
                        cz6Var = cz6Var2;
                        z = z4;
                        psVar = psVar2;
                        i = i3;
                        by6Var = by6Var2;
                        bid.g("MediaSessionImpl", "Exception in " + by6Var, e);
                        i3 = i + 1;
                        z4 = z;
                        psVar2 = psVar;
                        L = op5Var;
                        cz6Var2 = cz6Var;
                        z3 = true;
                    }
                } else {
                    cz6Var = cz6Var2;
                    z = z4;
                    op5Var = L;
                    psVar = psVar2;
                    i = i3;
                }
            } catch (DeadObjectException unused3) {
                cz6Var = cz6Var2;
                z = z4;
                op5Var = L;
            } catch (RemoteException e3) {
                e = e3;
                cz6Var = cz6Var2;
                z = z4;
                op5Var = L;
            }
            i3 = i + 1;
            z4 = z;
            psVar2 = psVar;
            L = op5Var;
            cz6Var2 = cz6Var;
            z3 = true;
        }
        boolean z8 = z3;
        this.a = z8;
        this.b = z8;
    }
}
