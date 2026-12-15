// default package

import android.content.Context;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class b7b {
    public final e a;
    public final long b;
    public final e41 c;
    public final y31 d;
    public final c41 e;
    public final f7b f;
    public int g;
    public long h;
    public va i;
    public final ArrayList j = new ArrayList();
    public final HashSet k = new HashSet();
    public final long l = System.currentTimeMillis();
    public boolean m = true;
    public boolean n;
    public boolean o;
    public final a7b p;

    /* JADX WARN: Type inference failed for: r2v0, types: [a7b, java.lang.Runnable] */
    public b7b(e eVar, long j) {
        final byte b = 1;
        final byte b2 = 0;
        ?? r2 = new Runnable(this) { // from class: a7b
            public final /* synthetic */ b7b b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                b7b b7bVar = this.b;
                switch (b3) {
                    case 0:
                        b7bVar.a();
                        break;
                    default:
                        if (!b7bVar.n && !b7bVar.o && b7bVar.m) {
                            b7bVar.n = true;
                            va vaVar = b7bVar.i;
                            if (vaVar != null) {
                                vaVar.a(b7bVar.k);
                            }
                            if (b7bVar.e != null) {
                                b7bVar.c.b();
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
        Context q = g7b.q(eVar);
        y31 y31Var = new y31(q, eVar.getResourceProvider());
        this.d = y31Var;
        y31Var.a.f(R.raw.stars_topup, 32, 32, null);
        f7b f7bVar = new f7b(q, eVar.getResourceProvider());
        this.f = f7bVar;
        f7bVar.b = 3000L;
        int i = gyb.pj;
        cyb resourceProvider = eVar.getResourceProvider();
        mja mjaVar = new mja((byte) 15);
        mja mjaVar2 = new mja((byte) 16);
        int P = izb.P(i, -1, 0, 0.0f, resourceProvider);
        mjaVar2.e(P, f7bVar);
        czb w = izb.w(101, f7bVar);
        w.c(i, -1, 0, 0.0f, resourceProvider);
        w.n = mjaVar;
        w.o = mjaVar2;
        w.m = false;
        w.g = P;
        c41 c41Var = new c41(eVar.getResourceProvider(), q, true, false);
        this.e = c41Var;
        c41Var.e(ki6.M0(2131744583, null));
        c41Var.b = new Runnable(this) { // from class: a7b
            public final /* synthetic */ b7b b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                b7b b7bVar = this.b;
                switch (b3) {
                    case 0:
                        b7bVar.a();
                        break;
                    default:
                        if (!b7bVar.n && !b7bVar.o && b7bVar.m) {
                            b7bVar.n = true;
                            va vaVar = b7bVar.i;
                            if (vaVar != null) {
                                vaVar.a(b7bVar.k);
                            }
                            if (b7bVar.e != null) {
                                b7bVar.c.b();
                                break;
                            }
                        }
                        break;
                }
            }
        };
        c41Var.addView(f7bVar, l3f.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        c41Var.e.setPadding(bm.M(12.0f), bm.M(8.0f), bm.M(30.0f), bm.M(8.0f));
        y31Var.setButton(c41Var);
        e41 b3 = m41.b0(eVar).b(y31Var, -1);
        this.c = b3;
        b3.s = false;
        b3.k(true);
        b3.w = new Runnable(this) { // from class: a7b
            public final /* synthetic */ b7b b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b2;
                b7b b7bVar = this.b;
                switch (b32) {
                    case 0:
                        b7bVar.a();
                        break;
                    default:
                        if (!b7bVar.n && !b7bVar.o && b7bVar.m) {
                            b7bVar.n = true;
                            va vaVar = b7bVar.i;
                            if (vaVar != null) {
                                vaVar.a(b7bVar.k);
                            }
                            if (b7bVar.e != null) {
                                b7bVar.c.b();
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
