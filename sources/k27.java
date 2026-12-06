// default package

import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class k27 extends Handler {
    public boolean a;
    public boolean b;
    public final /* synthetic */ m27 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k27(m27 m27Var, Looper looper) {
        super(looper);
        this.c = m27Var;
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
        m27 m27Var;
        boolean z;
        ys5 ys5Var;
        ht htVar;
        int i;
        l17 l17Var;
        x9c x9cVar;
        boolean z2;
        int i2;
        m27 m27Var2 = this.c;
        g47 g47Var = m27Var2.g;
        boolean z3 = true;
        if (message.what != 1) {
            i8d.g(message.what, "Invalid message what=");
            return;
        }
        en8 en8Var = m27Var2.s;
        m27Var2.t();
        uzb T0 = m27Var2.t.T0();
        m27Var2.t();
        en8 c = en8Var.c(T0, m27Var2.t.R0(), m27Var2.s.k);
        m27Var2.s = c;
        boolean z4 = this.a;
        boolean z5 = this.b;
        en8 b0 = g47Var.b0(c);
        f27 f27Var = g47Var.b;
        en8 a0 = g47Var.a0(b0);
        x9c x9cVar2 = a0.F;
        uzb uzbVar = a0.j;
        ys5 M = f27Var.M();
        ht htVar2 = (ht) f27Var.c;
        int i3 = 0;
        while (i3 < M.size()) {
            l17 l17Var2 = (l17) M.get(i3);
            try {
                if (f27Var.Y(l17Var2)) {
                    f27Var.E0();
                    uu2 uu2Var = (uu2) htVar2.get(l17Var2);
                    uu2Var.getClass();
                    uzb uzbVar2 = uu2Var.h;
                    f27Var.E0();
                    uu2 uu2Var2 = (uu2) htVar2.get(l17Var2);
                    uu2Var2.getClass();
                    x9c x9cVar3 = uu2Var2.i;
                    boolean z6 = (z4 && uzbVar.equals(uzbVar2)) ? z3 : false;
                    if (z5 && x9cVar2.equals(x9cVar3)) {
                        x9cVar = x9cVar3;
                        z2 = z3;
                    } else {
                        x9cVar = x9cVar3;
                        z2 = false;
                    }
                    zz0 S = f27Var.S(l17Var2);
                    if (S == null) {
                        if (!m27Var2.g(l17Var2)) {
                            break;
                        } else {
                            i2 = 0;
                        }
                    } else {
                        i2 = S.d();
                    }
                    f27Var.E0();
                    f27Var.E0();
                    f27Var.E0();
                    uu2 uu2Var3 = (uu2) htVar2.get(l17Var2);
                    tm8 tm8Var = uu2Var3 != null ? uu2Var3.e : null;
                    m27Var2.t();
                    tm8 a = e2f.a(tm8Var, m27Var2.t.q());
                    ys5Var = M;
                    try {
                        k17 k17Var = l17Var2.e;
                        k17Var.getClass();
                        z = z4;
                        l17Var = l17Var2;
                        boolean z7 = z6;
                        m27Var = m27Var2;
                        htVar = htVar2;
                        int i4 = i2;
                        i = i3;
                        try {
                            k17Var.h(i4, a0, a, z7, z2);
                            uzb uzbVar3 = z7 ? uzbVar2 : uzbVar;
                            x9c x9cVar4 = z2 ? x9cVar : x9cVar2;
                            f27Var.E0();
                            uu2 uu2Var4 = (uu2) htVar.get(l17Var);
                            if (uu2Var4 != null) {
                                uu2Var4.h = uzbVar3;
                                uu2Var4.i = x9cVar4;
                            }
                        } catch (DeadObjectException unused) {
                            g47Var.b.j0(l17Var);
                            i3 = i + 1;
                            z4 = z;
                            htVar2 = htVar;
                            M = ys5Var;
                            m27Var2 = m27Var;
                            z3 = true;
                        } catch (RemoteException e) {
                            e = e;
                            vnd.g("MediaSessionImpl", "Exception in " + l17Var, e);
                            i3 = i + 1;
                            z4 = z;
                            htVar2 = htVar;
                            M = ys5Var;
                            m27Var2 = m27Var;
                            z3 = true;
                        }
                    } catch (DeadObjectException unused2) {
                        m27Var = m27Var2;
                        z = z4;
                        htVar = htVar2;
                        i = i3;
                        l17Var = l17Var2;
                        g47Var.b.j0(l17Var);
                        i3 = i + 1;
                        z4 = z;
                        htVar2 = htVar;
                        M = ys5Var;
                        m27Var2 = m27Var;
                        z3 = true;
                    } catch (RemoteException e2) {
                        e = e2;
                        m27Var = m27Var2;
                        z = z4;
                        htVar = htVar2;
                        i = i3;
                        l17Var = l17Var2;
                        vnd.g("MediaSessionImpl", "Exception in " + l17Var, e);
                        i3 = i + 1;
                        z4 = z;
                        htVar2 = htVar;
                        M = ys5Var;
                        m27Var2 = m27Var;
                        z3 = true;
                    }
                } else {
                    m27Var = m27Var2;
                    z = z4;
                    ys5Var = M;
                    htVar = htVar2;
                    i = i3;
                }
            } catch (DeadObjectException unused3) {
                m27Var = m27Var2;
                z = z4;
                ys5Var = M;
            } catch (RemoteException e3) {
                e = e3;
                m27Var = m27Var2;
                z = z4;
                ys5Var = M;
            }
            i3 = i + 1;
            z4 = z;
            htVar2 = htVar;
            M = ys5Var;
            m27Var2 = m27Var;
            z3 = true;
        }
        boolean z8 = z3;
        this.a = z8;
        this.b = z8;
    }
}
