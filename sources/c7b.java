// default package

import android.content.Context;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class c7b {
    public final e a;
    public final long b;
    public final o41 c;
    public final i41 d;
    public final m41 e;
    public final g7b f;
    public int g;
    public long h;
    public ta i;
    public final ArrayList j = new ArrayList();
    public final HashSet k = new HashSet();
    public final long l = System.currentTimeMillis();
    public boolean m = true;
    public boolean n;
    public boolean o;
    public final b7b p;

    /* JADX WARN: Type inference failed for: r2v0, types: [b7b, java.lang.Runnable] */
    public c7b(e eVar, long j) {
        final byte b = 1;
        final byte b2 = 0;
        ?? r2 = new Runnable(this) { // from class: b7b
            public final /* synthetic */ c7b b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                c7b c7bVar = this.b;
                switch (b3) {
                    case 0:
                        c7bVar.a();
                        break;
                    default:
                        if (!c7bVar.n && !c7bVar.o && c7bVar.m) {
                            c7bVar.n = true;
                            ta taVar = c7bVar.i;
                            if (taVar != null) {
                                taVar.a(c7bVar.k);
                            }
                            if (c7bVar.e != null) {
                                c7bVar.c.b();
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
        Context q = h7b.q(eVar);
        i41 i41Var = new i41(q, eVar.getResourceProvider());
        this.d = i41Var;
        i41Var.a.f(R.raw.stars_topup, 32, 32, null);
        g7b g7bVar = new g7b(q, eVar.getResourceProvider());
        this.f = g7bVar;
        g7bVar.b = 3000L;
        int i = yle.pj;
        ule resourceProvider = eVar.getResourceProvider();
        xha xhaVar = new xha((byte) 19);
        xha xhaVar2 = new xha((byte) 20);
        int P = ane.P(i, -1, 0, 0.0f, resourceProvider);
        xhaVar2.a(P, g7bVar);
        ume w = ane.w(101, g7bVar);
        w.c(i, -1, 0, 0.0f, resourceProvider);
        w.n = xhaVar;
        w.o = xhaVar2;
        w.m = false;
        w.g = P;
        m41 m41Var = new m41(eVar.getResourceProvider(), q, true, false);
        this.e = m41Var;
        m41Var.e(fj6.M0(2131744443, null));
        m41Var.b = new Runnable(this) { // from class: b7b
            public final /* synthetic */ c7b b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                c7b c7bVar = this.b;
                switch (b3) {
                    case 0:
                        c7bVar.a();
                        break;
                    default:
                        if (!c7bVar.n && !c7bVar.o && c7bVar.m) {
                            c7bVar.n = true;
                            ta taVar = c7bVar.i;
                            if (taVar != null) {
                                taVar.a(c7bVar.k);
                            }
                            if (c7bVar.e != null) {
                                c7bVar.c.b();
                                break;
                            }
                        }
                        break;
                }
            }
        };
        m41Var.addView(g7bVar, euh.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        m41Var.e.setPadding(nm.M(12.0f), nm.M(8.0f), nm.M(30.0f), nm.M(8.0f));
        i41Var.setButton(m41Var);
        o41 b3 = v41.b0(eVar).b(i41Var, -1);
        this.c = b3;
        b3.s = false;
        b3.k(true);
        b3.w = new Runnable(this) { // from class: b7b
            public final /* synthetic */ c7b b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b2;
                c7b c7bVar = this.b;
                switch (b32) {
                    case 0:
                        c7bVar.a();
                        break;
                    default:
                        if (!c7bVar.n && !c7bVar.o && c7bVar.m) {
                            c7bVar.n = true;
                            ta taVar = c7bVar.i;
                            if (taVar != null) {
                                taVar.a(c7bVar.k);
                            }
                            if (c7bVar.e != null) {
                                c7bVar.c.b();
                                break;
                            }
                        }
                        break;
                }
            }
        };
        nm.r(r2);
        nm.i3(r2, 3000L);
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
