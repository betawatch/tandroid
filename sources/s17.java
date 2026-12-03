// default package

import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class s17 extends Handler {
    public boolean a;
    public boolean b;
    public final /* synthetic */ u17 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s17(u17 u17Var, Looper looper) {
        super(looper);
        this.c = u17Var;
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
        u17 u17Var;
        boolean z;
        is5 is5Var;
        bt btVar;
        int i;
        t07 t07Var;
        c8c c8cVar;
        boolean z2;
        int i2;
        u17 u17Var2 = this.c;
        o37 o37Var = u17Var2.g;
        boolean z3 = true;
        if (message.what != 1) {
            g7d.g(message.what, "Invalid message what=");
            return;
        }
        pl8 pl8Var = u17Var2.s;
        u17Var2.t();
        wxb T0 = u17Var2.t.T0();
        u17Var2.t();
        pl8 c = pl8Var.c(T0, u17Var2.t.R0(), u17Var2.s.k);
        u17Var2.s = c;
        boolean z4 = this.a;
        boolean z5 = this.b;
        pl8 b0 = o37Var.b0(c);
        n17 n17Var = o37Var.b;
        pl8 a0 = o37Var.a0(b0);
        c8c c8cVar2 = a0.F;
        wxb wxbVar = a0.j;
        is5 M = n17Var.M();
        bt btVar2 = (bt) n17Var.c;
        int i3 = 0;
        while (i3 < M.size()) {
            t07 t07Var2 = (t07) M.get(i3);
            try {
                if (n17Var.Y(t07Var2)) {
                    n17Var.F0();
                    pu2 pu2Var = (pu2) btVar2.get(t07Var2);
                    pu2Var.getClass();
                    wxb wxbVar2 = pu2Var.h;
                    n17Var.F0();
                    pu2 pu2Var2 = (pu2) btVar2.get(t07Var2);
                    pu2Var2.getClass();
                    c8c c8cVar3 = pu2Var2.i;
                    boolean z6 = (z4 && wxbVar.equals(wxbVar2)) ? z3 : false;
                    if (z5 && c8cVar2.equals(c8cVar3)) {
                        c8cVar = c8cVar3;
                        z2 = z3;
                    } else {
                        c8cVar = c8cVar3;
                        z2 = false;
                    }
                    tz0 S = n17Var.S(t07Var2);
                    if (S == null) {
                        if (!u17Var2.g(t07Var2)) {
                            break;
                        } else {
                            i2 = 0;
                        }
                    } else {
                        i2 = S.d();
                    }
                    n17Var.F0();
                    n17Var.F0();
                    n17Var.F0();
                    pu2 pu2Var3 = (pu2) btVar2.get(t07Var2);
                    el8 el8Var = pu2Var3 != null ? pu2Var3.e : null;
                    u17Var2.t();
                    el8 a = j0f.a(el8Var, u17Var2.t.q());
                    is5Var = M;
                    try {
                        s07 s07Var = t07Var2.e;
                        s07Var.getClass();
                        z = z4;
                        t07Var = t07Var2;
                        boolean z7 = z6;
                        u17Var = u17Var2;
                        btVar = btVar2;
                        int i4 = i2;
                        i = i3;
                        try {
                            s07Var.h(i4, a0, a, z7, z2);
                            wxb wxbVar3 = z7 ? wxbVar2 : wxbVar;
                            c8c c8cVar4 = z2 ? c8cVar : c8cVar2;
                            n17Var.F0();
                            pu2 pu2Var4 = (pu2) btVar.get(t07Var);
                            if (pu2Var4 != null) {
                                pu2Var4.h = wxbVar3;
                                pu2Var4.i = c8cVar4;
                            }
                        } catch (DeadObjectException unused) {
                            o37Var.b.k0(t07Var);
                            i3 = i + 1;
                            z4 = z;
                            btVar2 = btVar;
                            M = is5Var;
                            u17Var2 = u17Var;
                            z3 = true;
                        } catch (RemoteException e) {
                            e = e;
                            amd.g("MediaSessionImpl", "Exception in " + t07Var, e);
                            i3 = i + 1;
                            z4 = z;
                            btVar2 = btVar;
                            M = is5Var;
                            u17Var2 = u17Var;
                            z3 = true;
                        }
                    } catch (DeadObjectException unused2) {
                        u17Var = u17Var2;
                        z = z4;
                        btVar = btVar2;
                        i = i3;
                        t07Var = t07Var2;
                        o37Var.b.k0(t07Var);
                        i3 = i + 1;
                        z4 = z;
                        btVar2 = btVar;
                        M = is5Var;
                        u17Var2 = u17Var;
                        z3 = true;
                    } catch (RemoteException e2) {
                        e = e2;
                        u17Var = u17Var2;
                        z = z4;
                        btVar = btVar2;
                        i = i3;
                        t07Var = t07Var2;
                        amd.g("MediaSessionImpl", "Exception in " + t07Var, e);
                        i3 = i + 1;
                        z4 = z;
                        btVar2 = btVar;
                        M = is5Var;
                        u17Var2 = u17Var;
                        z3 = true;
                    }
                } else {
                    u17Var = u17Var2;
                    z = z4;
                    is5Var = M;
                    btVar = btVar2;
                    i = i3;
                }
            } catch (DeadObjectException unused3) {
                u17Var = u17Var2;
                z = z4;
                is5Var = M;
            } catch (RemoteException e3) {
                e = e3;
                u17Var = u17Var2;
                z = z4;
                is5Var = M;
            }
            i3 = i + 1;
            z4 = z;
            btVar2 = btVar;
            M = is5Var;
            u17Var2 = u17Var;
            z3 = true;
        }
        boolean z8 = z3;
        this.a = z8;
        this.b = z8;
    }
}
