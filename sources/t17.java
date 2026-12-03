// default package

import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class t17 extends Handler {
    public boolean a;
    public boolean b;
    public final /* synthetic */ v17 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t17(v17 v17Var, Looper looper) {
        super(looper);
        this.c = v17Var;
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
        v17 v17Var;
        boolean z;
        js5 js5Var;
        bt btVar;
        int i;
        u07 u07Var;
        d8c d8cVar;
        boolean z2;
        int i2;
        v17 v17Var2 = this.c;
        p37 p37Var = v17Var2.g;
        boolean z3 = true;
        if (message.what != 1) {
            h7d.g(message.what, "Invalid message what=");
            return;
        }
        ql8 ql8Var = v17Var2.s;
        v17Var2.t();
        xxb T0 = v17Var2.t.T0();
        v17Var2.t();
        ql8 c = ql8Var.c(T0, v17Var2.t.R0(), v17Var2.s.k);
        v17Var2.s = c;
        boolean z4 = this.a;
        boolean z5 = this.b;
        ql8 b0 = p37Var.b0(c);
        o17 o17Var = p37Var.b;
        ql8 a0 = p37Var.a0(b0);
        d8c d8cVar2 = a0.F;
        xxb xxbVar = a0.j;
        js5 M = o17Var.M();
        bt btVar2 = (bt) o17Var.c;
        int i3 = 0;
        while (i3 < M.size()) {
            u07 u07Var2 = (u07) M.get(i3);
            try {
                if (o17Var.Y(u07Var2)) {
                    o17Var.F0();
                    pu2 pu2Var = (pu2) btVar2.get(u07Var2);
                    pu2Var.getClass();
                    xxb xxbVar2 = pu2Var.h;
                    o17Var.F0();
                    pu2 pu2Var2 = (pu2) btVar2.get(u07Var2);
                    pu2Var2.getClass();
                    d8c d8cVar3 = pu2Var2.i;
                    boolean z6 = (z4 && xxbVar.equals(xxbVar2)) ? z3 : false;
                    if (z5 && d8cVar2.equals(d8cVar3)) {
                        d8cVar = d8cVar3;
                        z2 = z3;
                    } else {
                        d8cVar = d8cVar3;
                        z2 = false;
                    }
                    tz0 S = o17Var.S(u07Var2);
                    if (S == null) {
                        if (!v17Var2.g(u07Var2)) {
                            break;
                        } else {
                            i2 = 0;
                        }
                    } else {
                        i2 = S.d();
                    }
                    o17Var.F0();
                    o17Var.F0();
                    o17Var.F0();
                    pu2 pu2Var3 = (pu2) btVar2.get(u07Var2);
                    fl8 fl8Var = pu2Var3 != null ? pu2Var3.e : null;
                    v17Var2.t();
                    fl8 a = k0f.a(fl8Var, v17Var2.t.q());
                    js5Var = M;
                    try {
                        t07 t07Var = u07Var2.e;
                        t07Var.getClass();
                        z = z4;
                        u07Var = u07Var2;
                        boolean z7 = z6;
                        v17Var = v17Var2;
                        btVar = btVar2;
                        int i4 = i2;
                        i = i3;
                        try {
                            t07Var.h(i4, a0, a, z7, z2);
                            xxb xxbVar3 = z7 ? xxbVar2 : xxbVar;
                            d8c d8cVar4 = z2 ? d8cVar : d8cVar2;
                            o17Var.F0();
                            pu2 pu2Var4 = (pu2) btVar.get(u07Var);
                            if (pu2Var4 != null) {
                                pu2Var4.h = xxbVar3;
                                pu2Var4.i = d8cVar4;
                            }
                        } catch (DeadObjectException unused) {
                            p37Var.b.k0(u07Var);
                            i3 = i + 1;
                            z4 = z;
                            btVar2 = btVar;
                            M = js5Var;
                            v17Var2 = v17Var;
                            z3 = true;
                        } catch (RemoteException e) {
                            e = e;
                            bmd.g("MediaSessionImpl", "Exception in " + u07Var, e);
                            i3 = i + 1;
                            z4 = z;
                            btVar2 = btVar;
                            M = js5Var;
                            v17Var2 = v17Var;
                            z3 = true;
                        }
                    } catch (DeadObjectException unused2) {
                        v17Var = v17Var2;
                        z = z4;
                        btVar = btVar2;
                        i = i3;
                        u07Var = u07Var2;
                        p37Var.b.k0(u07Var);
                        i3 = i + 1;
                        z4 = z;
                        btVar2 = btVar;
                        M = js5Var;
                        v17Var2 = v17Var;
                        z3 = true;
                    } catch (RemoteException e2) {
                        e = e2;
                        v17Var = v17Var2;
                        z = z4;
                        btVar = btVar2;
                        i = i3;
                        u07Var = u07Var2;
                        bmd.g("MediaSessionImpl", "Exception in " + u07Var, e);
                        i3 = i + 1;
                        z4 = z;
                        btVar2 = btVar;
                        M = js5Var;
                        v17Var2 = v17Var;
                        z3 = true;
                    }
                } else {
                    v17Var = v17Var2;
                    z = z4;
                    js5Var = M;
                    btVar = btVar2;
                    i = i3;
                }
            } catch (DeadObjectException unused3) {
                v17Var = v17Var2;
                z = z4;
                js5Var = M;
            } catch (RemoteException e3) {
                e = e3;
                v17Var = v17Var2;
                z = z4;
                js5Var = M;
            }
            i3 = i + 1;
            z4 = z;
            btVar2 = btVar;
            M = js5Var;
            v17Var2 = v17Var;
            z3 = true;
        }
        boolean z8 = z3;
        this.a = z8;
        this.b = z8;
    }
}
