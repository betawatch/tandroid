// default package

import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class u17 extends Handler {
    public boolean a;
    public boolean b;
    public final /* synthetic */ w17 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u17(w17 w17Var, Looper looper) {
        super(looper);
        this.c = w17Var;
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
        w17 w17Var;
        boolean z;
        ks5 ks5Var;
        ct ctVar;
        int i;
        u07 u07Var;
        d8c d8cVar;
        boolean z2;
        int i2;
        w17 w17Var2 = this.c;
        q37 q37Var = w17Var2.g;
        boolean z3 = true;
        if (message.what != 1) {
            h7d.g(message.what, "Invalid message what=");
            return;
        }
        ql8 ql8Var = w17Var2.s;
        w17Var2.t();
        wxb T0 = w17Var2.t.T0();
        w17Var2.t();
        ql8 c = ql8Var.c(T0, w17Var2.t.R0(), w17Var2.s.k);
        w17Var2.s = c;
        boolean z4 = this.a;
        boolean z5 = this.b;
        ql8 b0 = q37Var.b0(c);
        p17 p17Var = q37Var.b;
        ql8 a0 = q37Var.a0(b0);
        d8c d8cVar2 = a0.F;
        wxb wxbVar = a0.j;
        ks5 M = p17Var.M();
        ct ctVar2 = (ct) p17Var.c;
        int i3 = 0;
        while (i3 < M.size()) {
            u07 u07Var2 = (u07) M.get(i3);
            try {
                if (p17Var.Y(u07Var2)) {
                    p17Var.F0();
                    qu2 qu2Var = (qu2) ctVar2.get(u07Var2);
                    qu2Var.getClass();
                    wxb wxbVar2 = qu2Var.h;
                    p17Var.F0();
                    qu2 qu2Var2 = (qu2) ctVar2.get(u07Var2);
                    qu2Var2.getClass();
                    d8c d8cVar3 = qu2Var2.i;
                    boolean z6 = (z4 && wxbVar.equals(wxbVar2)) ? z3 : false;
                    if (z5 && d8cVar2.equals(d8cVar3)) {
                        d8cVar = d8cVar3;
                        z2 = z3;
                    } else {
                        d8cVar = d8cVar3;
                        z2 = false;
                    }
                    uz0 S = p17Var.S(u07Var2);
                    if (S == null) {
                        if (!w17Var2.g(u07Var2)) {
                            break;
                        } else {
                            i2 = 0;
                        }
                    } else {
                        i2 = S.d();
                    }
                    p17Var.F0();
                    p17Var.F0();
                    p17Var.F0();
                    qu2 qu2Var3 = (qu2) ctVar2.get(u07Var2);
                    fl8 fl8Var = qu2Var3 != null ? qu2Var3.e : null;
                    w17Var2.t();
                    fl8 a = j0f.a(fl8Var, w17Var2.t.q());
                    ks5Var = M;
                    try {
                        t07 t07Var = u07Var2.e;
                        t07Var.getClass();
                        z = z4;
                        u07Var = u07Var2;
                        boolean z7 = z6;
                        w17Var = w17Var2;
                        ctVar = ctVar2;
                        int i4 = i2;
                        i = i3;
                        try {
                            t07Var.h(i4, a0, a, z7, z2);
                            wxb wxbVar3 = z7 ? wxbVar2 : wxbVar;
                            d8c d8cVar4 = z2 ? d8cVar : d8cVar2;
                            p17Var.F0();
                            qu2 qu2Var4 = (qu2) ctVar.get(u07Var);
                            if (qu2Var4 != null) {
                                qu2Var4.h = wxbVar3;
                                qu2Var4.i = d8cVar4;
                            }
                        } catch (DeadObjectException unused) {
                            q37Var.b.k0(u07Var);
                            i3 = i + 1;
                            z4 = z;
                            ctVar2 = ctVar;
                            M = ks5Var;
                            w17Var2 = w17Var;
                            z3 = true;
                        } catch (RemoteException e) {
                            e = e;
                            amd.g("MediaSessionImpl", "Exception in " + u07Var, e);
                            i3 = i + 1;
                            z4 = z;
                            ctVar2 = ctVar;
                            M = ks5Var;
                            w17Var2 = w17Var;
                            z3 = true;
                        }
                    } catch (DeadObjectException unused2) {
                        w17Var = w17Var2;
                        z = z4;
                        ctVar = ctVar2;
                        i = i3;
                        u07Var = u07Var2;
                        q37Var.b.k0(u07Var);
                        i3 = i + 1;
                        z4 = z;
                        ctVar2 = ctVar;
                        M = ks5Var;
                        w17Var2 = w17Var;
                        z3 = true;
                    } catch (RemoteException e2) {
                        e = e2;
                        w17Var = w17Var2;
                        z = z4;
                        ctVar = ctVar2;
                        i = i3;
                        u07Var = u07Var2;
                        amd.g("MediaSessionImpl", "Exception in " + u07Var, e);
                        i3 = i + 1;
                        z4 = z;
                        ctVar2 = ctVar;
                        M = ks5Var;
                        w17Var2 = w17Var;
                        z3 = true;
                    }
                } else {
                    w17Var = w17Var2;
                    z = z4;
                    ks5Var = M;
                    ctVar = ctVar2;
                    i = i3;
                }
            } catch (DeadObjectException unused3) {
                w17Var = w17Var2;
                z = z4;
                ks5Var = M;
            } catch (RemoteException e3) {
                e = e3;
                w17Var = w17Var2;
                z = z4;
                ks5Var = M;
            }
            i3 = i + 1;
            z4 = z;
            ctVar2 = ctVar;
            M = ks5Var;
            w17Var2 = w17Var;
            z3 = true;
        }
        boolean z8 = z3;
        this.a = z8;
        this.b = z8;
    }
}
