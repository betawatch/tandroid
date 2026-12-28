// default package

import android.content.Context;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class j5b {
    public final e a;
    public final long b;
    public final n41 c;
    public final h41 d;
    public final l41 e;
    public final n5b f;
    public int g;
    public long h;
    public ta i;
    public final ArrayList j = new ArrayList();
    public final HashSet k = new HashSet();
    public final long l = System.currentTimeMillis();
    public boolean m = true;
    public boolean n;
    public boolean o;
    public final i5b p;

    /* JADX WARN: Type inference failed for: r2v0, types: [i5b, java.lang.Runnable] */
    public j5b(e eVar, long j) {
        final byte b = 1;
        final byte b2 = 0;
        ?? r2 = new Runnable(this) { // from class: i5b
            public final /* synthetic */ j5b b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                j5b j5bVar = this.b;
                switch (b3) {
                    case 0:
                        j5bVar.a();
                        break;
                    default:
                        if (!j5bVar.n && !j5bVar.o && j5bVar.m) {
                            j5bVar.n = true;
                            ta taVar = j5bVar.i;
                            if (taVar != null) {
                                taVar.a(j5bVar.k);
                            }
                            if (j5bVar.e != null) {
                                j5bVar.c.b();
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
        Context q = o5b.q(eVar);
        h41 h41Var = new h41(q, eVar.getResourceProvider());
        this.d = h41Var;
        h41Var.a.f(R.raw.stars_topup, 32, 32, null);
        n5b n5bVar = new n5b(q, eVar.getResourceProvider());
        this.f = n5bVar;
        n5bVar.b = 3000L;
        int i = aje.pj;
        wie resourceProvider = eVar.getResourceProvider();
        t6a t6aVar = new t6a((byte) 20);
        t6a t6aVar2 = new t6a((byte) 21);
        int P = cke.P(i, -1, 0, 0.0f, resourceProvider);
        t6aVar2.b(P, n5bVar);
        wje w = cke.w(101, n5bVar);
        w.c(i, -1, 0, 0.0f, resourceProvider);
        w.n = t6aVar;
        w.o = t6aVar2;
        w.m = false;
        w.g = P;
        l41 l41Var = new l41(eVar.getResourceProvider(), q, true, false);
        this.e = l41Var;
        l41Var.e(ki6.M0(2131744476, null));
        l41Var.b = new Runnable(this) { // from class: i5b
            public final /* synthetic */ j5b b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                j5b j5bVar = this.b;
                switch (b3) {
                    case 0:
                        j5bVar.a();
                        break;
                    default:
                        if (!j5bVar.n && !j5bVar.o && j5bVar.m) {
                            j5bVar.n = true;
                            ta taVar = j5bVar.i;
                            if (taVar != null) {
                                taVar.a(j5bVar.k);
                            }
                            if (j5bVar.e != null) {
                                j5bVar.c.b();
                                break;
                            }
                        }
                        break;
                }
            }
        };
        l41Var.addView(n5bVar, nqh.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        l41Var.e.setPadding(nm.M(12.0f), nm.M(8.0f), nm.M(30.0f), nm.M(8.0f));
        h41Var.setButton(l41Var);
        n41 b3 = u41.b0(eVar).b(h41Var, -1);
        this.c = b3;
        b3.s = false;
        b3.k(true);
        b3.w = new Runnable(this) { // from class: i5b
            public final /* synthetic */ j5b b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b2;
                j5b j5bVar = this.b;
                switch (b32) {
                    case 0:
                        j5bVar.a();
                        break;
                    default:
                        if (!j5bVar.n && !j5bVar.o && j5bVar.m) {
                            j5bVar.n = true;
                            ta taVar = j5bVar.i;
                            if (taVar != null) {
                                taVar.a(j5bVar.k);
                            }
                            if (j5bVar.e != null) {
                                j5bVar.c.b();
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
