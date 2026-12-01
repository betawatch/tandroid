// default package

import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class a17 extends Handler {
    public boolean a;
    public boolean b;
    public final /* synthetic */ c17 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a17(c17 c17Var, Looper looper) {
        super(looper);
        this.c = c17Var;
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
        c17 c17Var;
        boolean z;
        pr5 pr5Var;
        os osVar;
        int i;
        b07 b07Var;
        i7c i7cVar;
        boolean z2;
        int i2;
        c17 c17Var2 = this.c;
        w27 w27Var = c17Var2.g;
        boolean z3 = true;
        if (message.what != 1) {
            s5d.g(message.what, "Invalid message what=");
            return;
        }
        yk8 yk8Var = c17Var2.s;
        c17Var2.t();
        cxb T0 = c17Var2.t.T0();
        c17Var2.t();
        yk8 c = yk8Var.c(T0, c17Var2.t.R0(), c17Var2.s.k);
        c17Var2.s = c;
        boolean z4 = this.a;
        boolean z5 = this.b;
        yk8 b0 = w27Var.b0(c);
        v07 v07Var = w27Var.b;
        yk8 a0 = w27Var.a0(b0);
        i7c i7cVar2 = a0.F;
        cxb cxbVar = a0.j;
        pr5 N = v07Var.N();
        os osVar2 = (os) v07Var.c;
        int i3 = 0;
        while (i3 < N.size()) {
            b07 b07Var2 = (b07) N.get(i3);
            try {
                if (v07Var.Y(b07Var2)) {
                    v07Var.F0();
                    xt2 xt2Var = (xt2) osVar2.get(b07Var2);
                    xt2Var.getClass();
                    cxb cxbVar2 = xt2Var.h;
                    v07Var.F0();
                    xt2 xt2Var2 = (xt2) osVar2.get(b07Var2);
                    xt2Var2.getClass();
                    i7c i7cVar3 = xt2Var2.i;
                    boolean z6 = (z4 && cxbVar.equals(cxbVar2)) ? z3 : false;
                    if (z5 && i7cVar2.equals(i7cVar3)) {
                        i7cVar = i7cVar3;
                        z2 = z3;
                    } else {
                        i7cVar = i7cVar3;
                        z2 = false;
                    }
                    hz0 S = v07Var.S(b07Var2);
                    if (S == null) {
                        if (!c17Var2.g(b07Var2)) {
                            break;
                        } else {
                            i2 = 0;
                        }
                    } else {
                        i2 = S.d();
                    }
                    v07Var.F0();
                    v07Var.F0();
                    v07Var.F0();
                    xt2 xt2Var3 = (xt2) osVar2.get(b07Var2);
                    nk8 nk8Var = xt2Var3 != null ? xt2Var3.e : null;
                    c17Var2.t();
                    nk8 a = lze.a(nk8Var, c17Var2.t.q());
                    pr5Var = N;
                    try {
                        a07 a07Var = b07Var2.e;
                        a07Var.getClass();
                        z = z4;
                        b07Var = b07Var2;
                        boolean z7 = z6;
                        c17Var = c17Var2;
                        osVar = osVar2;
                        int i4 = i2;
                        i = i3;
                        try {
                            a07Var.h(i4, a0, a, z7, z2);
                            cxb cxbVar3 = z7 ? cxbVar2 : cxbVar;
                            i7c i7cVar4 = z2 ? i7cVar : i7cVar2;
                            v07Var.F0();
                            xt2 xt2Var4 = (xt2) osVar.get(b07Var);
                            if (xt2Var4 != null) {
                                xt2Var4.h = cxbVar3;
                                xt2Var4.i = i7cVar4;
                            }
                        } catch (DeadObjectException unused) {
                            w27Var.b.j0(b07Var);
                            i3 = i + 1;
                            z4 = z;
                            osVar2 = osVar;
                            N = pr5Var;
                            c17Var2 = c17Var;
                            z3 = true;
                        } catch (RemoteException e) {
                            e = e;
                            ald.g("MediaSessionImpl", "Exception in " + b07Var, e);
                            i3 = i + 1;
                            z4 = z;
                            osVar2 = osVar;
                            N = pr5Var;
                            c17Var2 = c17Var;
                            z3 = true;
                        }
                    } catch (DeadObjectException unused2) {
                        c17Var = c17Var2;
                        z = z4;
                        osVar = osVar2;
                        i = i3;
                        b07Var = b07Var2;
                        w27Var.b.j0(b07Var);
                        i3 = i + 1;
                        z4 = z;
                        osVar2 = osVar;
                        N = pr5Var;
                        c17Var2 = c17Var;
                        z3 = true;
                    } catch (RemoteException e2) {
                        e = e2;
                        c17Var = c17Var2;
                        z = z4;
                        osVar = osVar2;
                        i = i3;
                        b07Var = b07Var2;
                        ald.g("MediaSessionImpl", "Exception in " + b07Var, e);
                        i3 = i + 1;
                        z4 = z;
                        osVar2 = osVar;
                        N = pr5Var;
                        c17Var2 = c17Var;
                        z3 = true;
                    }
                } else {
                    c17Var = c17Var2;
                    z = z4;
                    pr5Var = N;
                    osVar = osVar2;
                    i = i3;
                }
            } catch (DeadObjectException unused3) {
                c17Var = c17Var2;
                z = z4;
                pr5Var = N;
            } catch (RemoteException e3) {
                e = e3;
                c17Var = c17Var2;
                z = z4;
                pr5Var = N;
            }
            i3 = i + 1;
            z4 = z;
            osVar2 = osVar;
            N = pr5Var;
            c17Var2 = c17Var;
            z3 = true;
        }
        boolean z8 = z3;
        this.a = z8;
        this.b = z8;
    }
}
