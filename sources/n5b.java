// default package

import android.content.Context;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class n5b {
    public final e a;
    public final long b;
    public final e41 c;
    public final y31 d;
    public final c41 e;
    public final r5b f;
    public int g;
    public long h;
    public va i;
    public final ArrayList j = new ArrayList();
    public final HashSet k = new HashSet();
    public final long l = System.currentTimeMillis();
    public boolean m = true;
    public boolean n;
    public boolean o;
    public final m5b p;

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Runnable, m5b] */
    public n5b(e eVar, long j) {
        final byte b = 1;
        final byte b2 = 0;
        ?? r2 = new Runnable(this) { // from class: m5b
            public final /* synthetic */ n5b b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                n5b n5bVar = this.b;
                switch (b3) {
                    case 0:
                        n5bVar.a();
                        break;
                    default:
                        if (!n5bVar.n && !n5bVar.o && n5bVar.m) {
                            n5bVar.n = true;
                            va vaVar = n5bVar.i;
                            if (vaVar != null) {
                                vaVar.a(n5bVar.k);
                            }
                            if (n5bVar.e != null) {
                                n5bVar.c.b();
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
        Context q = s5b.q(eVar);
        y31 y31Var = new y31(q, eVar.getResourceProvider());
        this.d = y31Var;
        y31Var.a.f(R.raw.stars_topup, 32, 32, null);
        r5b r5bVar = new r5b(q, eVar.getResourceProvider());
        this.f = r5bVar;
        r5bVar.b = 3000L;
        int i = nwb.vj;
        iwb resourceProvider = eVar.getResourceProvider();
        zma zmaVar = new zma((byte) 12);
        zma zmaVar2 = new zma((byte) 13);
        int P = lxb.P(i, -1, 0, 0.0f, resourceProvider);
        zmaVar2.c(P, r5bVar);
        fxb w = lxb.w(101, r5bVar);
        w.c(i, -1, 0, 0.0f, resourceProvider);
        w.n = zmaVar;
        w.o = zmaVar2;
        w.m = false;
        w.g = P;
        c41 c41Var = new c41(eVar.getResourceProvider(), q, true, false);
        this.e = c41Var;
        c41Var.e(kh6.M0(2131744613, null));
        c41Var.b = new Runnable(this) { // from class: m5b
            public final /* synthetic */ n5b b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                n5b n5bVar = this.b;
                switch (b3) {
                    case 0:
                        n5bVar.a();
                        break;
                    default:
                        if (!n5bVar.n && !n5bVar.o && n5bVar.m) {
                            n5bVar.n = true;
                            va vaVar = n5bVar.i;
                            if (vaVar != null) {
                                vaVar.a(n5bVar.k);
                            }
                            if (n5bVar.e != null) {
                                n5bVar.c.b();
                                break;
                            }
                        }
                        break;
                }
            }
        };
        c41Var.addView(r5bVar, k1f.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        c41Var.e.setPadding(bm.M(12.0f), bm.M(8.0f), bm.M(30.0f), bm.M(8.0f));
        y31Var.setButton(c41Var);
        e41 b3 = m41.b0(eVar).b(y31Var, -1);
        this.c = b3;
        b3.s = false;
        b3.k(true);
        b3.w = new Runnable(this) { // from class: m5b
            public final /* synthetic */ n5b b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b2;
                n5b n5bVar = this.b;
                switch (b32) {
                    case 0:
                        n5bVar.a();
                        break;
                    default:
                        if (!n5bVar.n && !n5bVar.o && n5bVar.m) {
                            n5bVar.n = true;
                            va vaVar = n5bVar.i;
                            if (vaVar != null) {
                                vaVar.a(n5bVar.k);
                            }
                            if (n5bVar.e != null) {
                                n5bVar.c.b();
                                break;
                            }
                        }
                        break;
                }
            }
        };
        bm.r(r2);
        bm.g3(r2, 3000L);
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
