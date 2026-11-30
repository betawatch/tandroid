// default package

import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class b07 extends Handler {
    public boolean a;
    public boolean b;
    public final /* synthetic */ d07 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b07(d07 d07Var, Looper looper) {
        super(looper);
        this.c = d07Var;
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
        d07 d07Var;
        boolean z;
        sq5 sq5Var;
        ps psVar;
        int i;
        cz6 cz6Var;
        d6c d6cVar;
        boolean z2;
        int i2;
        d07 d07Var2 = this.c;
        x17 x17Var = d07Var2.g;
        boolean z3 = true;
        if (message.what != 1) {
            p4d.g(message.what, "Invalid message what=");
            return;
        }
        uj8 uj8Var = d07Var2.s;
        d07Var2.t();
        xvb T0 = d07Var2.t.T0();
        d07Var2.t();
        uj8 c = uj8Var.c(T0, d07Var2.t.R0(), d07Var2.s.k);
        d07Var2.s = c;
        boolean z4 = this.a;
        boolean z5 = this.b;
        uj8 b0 = x17Var.b0(c);
        wz6 wz6Var = x17Var.b;
        uj8 a0 = x17Var.a0(b0);
        d6c d6cVar2 = a0.F;
        xvb xvbVar = a0.j;
        sq5 L = wz6Var.L();
        ps psVar2 = (ps) wz6Var.c;
        int i3 = 0;
        while (i3 < L.size()) {
            cz6 cz6Var2 = (cz6) L.get(i3);
            try {
                if (wz6Var.W(cz6Var2)) {
                    wz6Var.B0();
                    et2 et2Var = (et2) psVar2.get(cz6Var2);
                    et2Var.getClass();
                    xvb xvbVar2 = et2Var.h;
                    wz6Var.B0();
                    et2 et2Var2 = (et2) psVar2.get(cz6Var2);
                    et2Var2.getClass();
                    d6c d6cVar3 = et2Var2.i;
                    boolean z6 = (z4 && xvbVar.equals(xvbVar2)) ? z3 : false;
                    if (z5 && d6cVar2.equals(d6cVar3)) {
                        d6cVar = d6cVar3;
                        z2 = z3;
                    } else {
                        d6cVar = d6cVar3;
                        z2 = false;
                    }
                    wy0 Q = wz6Var.Q(cz6Var2);
                    if (Q == null) {
                        if (!d07Var2.g(cz6Var2)) {
                            break;
                        } else {
                            i2 = 0;
                        }
                    } else {
                        i2 = Q.d();
                    }
                    wz6Var.B0();
                    wz6Var.B0();
                    wz6Var.B0();
                    et2 et2Var3 = (et2) psVar2.get(cz6Var2);
                    jj8 jj8Var = et2Var3 != null ? et2Var3.e : null;
                    d07Var2.t();
                    jj8 a = iye.a(jj8Var, d07Var2.t.q());
                    sq5Var = L;
                    try {
                        bz6 bz6Var = cz6Var2.e;
                        bz6Var.getClass();
                        z = z4;
                        cz6Var = cz6Var2;
                        boolean z7 = z6;
                        d07Var = d07Var2;
                        psVar = psVar2;
                        int i4 = i2;
                        i = i3;
                        try {
                            bz6Var.h(i4, a0, a, z7, z2);
                            xvb xvbVar3 = z7 ? xvbVar2 : xvbVar;
                            d6c d6cVar4 = z2 ? d6cVar : d6cVar2;
                            wz6Var.B0();
                            et2 et2Var4 = (et2) psVar.get(cz6Var);
                            if (et2Var4 != null) {
                                et2Var4.h = xvbVar3;
                                et2Var4.i = d6cVar4;
                            }
                        } catch (DeadObjectException unused) {
                            x17Var.b.g0(cz6Var);
                            i3 = i + 1;
                            z4 = z;
                            psVar2 = psVar;
                            L = sq5Var;
                            d07Var2 = d07Var;
                            z3 = true;
                        } catch (RemoteException e) {
                            e = e;
                            xjd.g("MediaSessionImpl", "Exception in " + cz6Var, e);
                            i3 = i + 1;
                            z4 = z;
                            psVar2 = psVar;
                            L = sq5Var;
                            d07Var2 = d07Var;
                            z3 = true;
                        }
                    } catch (DeadObjectException unused2) {
                        d07Var = d07Var2;
                        z = z4;
                        psVar = psVar2;
                        i = i3;
                        cz6Var = cz6Var2;
                        x17Var.b.g0(cz6Var);
                        i3 = i + 1;
                        z4 = z;
                        psVar2 = psVar;
                        L = sq5Var;
                        d07Var2 = d07Var;
                        z3 = true;
                    } catch (RemoteException e2) {
                        e = e2;
                        d07Var = d07Var2;
                        z = z4;
                        psVar = psVar2;
                        i = i3;
                        cz6Var = cz6Var2;
                        xjd.g("MediaSessionImpl", "Exception in " + cz6Var, e);
                        i3 = i + 1;
                        z4 = z;
                        psVar2 = psVar;
                        L = sq5Var;
                        d07Var2 = d07Var;
                        z3 = true;
                    }
                } else {
                    d07Var = d07Var2;
                    z = z4;
                    sq5Var = L;
                    psVar = psVar2;
                    i = i3;
                }
            } catch (DeadObjectException unused3) {
                d07Var = d07Var2;
                z = z4;
                sq5Var = L;
            } catch (RemoteException e3) {
                e = e3;
                d07Var = d07Var2;
                z = z4;
                sq5Var = L;
            }
            i3 = i + 1;
            z4 = z;
            psVar2 = psVar;
            L = sq5Var;
            d07Var2 = d07Var;
            z3 = true;
        }
        boolean z8 = z3;
        this.a = z8;
        this.b = z8;
    }
}
