// default package

import android.content.Context;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class g0b {
    public final e a;
    public final long b;
    public final c41 c;
    public final w31 d;
    public final a41 e;
    public final k0b f;
    public int g;
    public long h;
    public va i;
    public final ArrayList j = new ArrayList();
    public final HashSet k = new HashSet();
    public final long l = System.currentTimeMillis();
    public boolean m = true;
    public boolean n;
    public boolean o;
    public final f0b p;

    /* JADX WARN: Type inference failed for: r2v0, types: [f0b, java.lang.Runnable] */
    public g0b(e eVar, long j) {
        final byte b = 1;
        final byte b2 = 0;
        ?? r2 = new Runnable(this) { // from class: f0b
            public final /* synthetic */ g0b b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                g0b g0bVar = this.b;
                switch (b3) {
                    case 0:
                        g0bVar.a();
                        break;
                    default:
                        if (!g0bVar.n && !g0bVar.o && g0bVar.m) {
                            g0bVar.n = true;
                            va vaVar = g0bVar.i;
                            if (vaVar != null) {
                                vaVar.a(g0bVar.k);
                            }
                            if (g0bVar.e != null) {
                                g0bVar.c.b();
                                break;
                            }
                        }
                        break;
                }
            }
        };
        this.p = r2;
        this.a = eVar;
        this.b = j;
        Context q = l0b.q(eVar);
        w31 w31Var = new w31(q, eVar.getResourceProvider());
        this.d = w31Var;
        w31Var.a.f(R.raw.stars_topup, 32, 32, null);
        k0b k0bVar = new k0b(q, eVar.getResourceProvider());
        this.f = k0bVar;
        k0bVar.b = 3000L;
        int i = ave.pj;
        wue resourceProvider = eVar.getResourceProvider();
        qba qbaVar = new qba((byte) 19);
        qba qbaVar2 = new qba((byte) 20);
        int P = bwe.P(i, -1, 0, 0.0f, resourceProvider);
        qbaVar2.b(P, k0bVar);
        vve w = bwe.w(101, k0bVar);
        w.c(i, -1, 0, 0.0f, resourceProvider);
        w.n = qbaVar;
        w.o = qbaVar2;
        w.m = false;
        w.g = P;
        a41 a41Var = new a41(eVar.getResourceProvider(), q, true, false);
        this.e = a41Var;
        a41Var.e(rf6.M0(2131744441, null));
        a41Var.b = new Runnable(this) { // from class: f0b
            public final /* synthetic */ g0b b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                g0b g0bVar = this.b;
                switch (b3) {
                    case 0:
                        g0bVar.a();
                        break;
                    default:
                        if (!g0bVar.n && !g0bVar.o && g0bVar.m) {
                            g0bVar.n = true;
                            va vaVar = g0bVar.i;
                            if (vaVar != null) {
                                vaVar.a(g0bVar.k);
                            }
                            if (g0bVar.e != null) {
                                g0bVar.c.b();
                                break;
                            }
                        }
                        break;
                }
            }
        };
        a41Var.addView(k0bVar, g2i.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        a41Var.e.setPadding(pm.M(12.0f), pm.M(8.0f), pm.M(30.0f), pm.M(8.0f));
        w31Var.setButton(a41Var);
        c41 b3 = j41.b0(eVar).b(w31Var, -1);
        this.c = b3;
        b3.s = false;
        b3.k(true);
        b3.w = new Runnable(this) { // from class: f0b
            public final /* synthetic */ g0b b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b2;
                g0b g0bVar = this.b;
                switch (b32) {
                    case 0:
                        g0bVar.a();
                        break;
                    default:
                        if (!g0bVar.n && !g0bVar.o && g0bVar.m) {
                            g0bVar.n = true;
                            va vaVar = g0bVar.i;
                            if (vaVar != null) {
                                vaVar.a(g0bVar.k);
                            }
                            if (g0bVar.e != null) {
                                g0bVar.c.b();
                                break;
                            }
                        }
                        break;
                }
            }
        };
        pm.r(r2);
        pm.i3(r2, 3000L);
    }

    public final void a() {
        if (this.n || this.o) {
            return;
        }
        this.o = true;
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
        if (this.e != null) {
            this.c.b();
        }
    }
}
