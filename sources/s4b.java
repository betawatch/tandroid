// default package

import android.content.Context;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class s4b {
    public final e a;
    public final long b;
    public final z31 c;
    public final t31 d;
    public final x31 e;
    public final w4b f;
    public int g;
    public long h;
    public ua i;
    public final ArrayList j = new ArrayList();
    public final HashSet k = new HashSet();
    public final long l = System.currentTimeMillis();
    public boolean m = true;
    public boolean n;
    public boolean o;
    public final r4b p;

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Runnable, r4b] */
    public s4b(e eVar, long j) {
        final byte b = 1;
        final byte b2 = 0;
        ?? r2 = new Runnable(this) { // from class: r4b
            public final /* synthetic */ s4b b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                s4b s4bVar = this.b;
                switch (b3) {
                    case 0:
                        s4bVar.a();
                        break;
                    default:
                        if (!s4bVar.n && !s4bVar.o && s4bVar.m) {
                            s4bVar.n = true;
                            ua uaVar = s4bVar.i;
                            if (uaVar != null) {
                                uaVar.a(s4bVar.k);
                            }
                            if (s4bVar.e != null) {
                                s4bVar.c.b();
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
        Context q = x4b.q(eVar);
        t31 t31Var = new t31(q, eVar.getResourceProvider());
        this.d = t31Var;
        t31Var.a.f(R.raw.stars_topup, 32, 32, null);
        w4b w4bVar = new w4b(q, eVar.getResourceProvider());
        this.f = w4bVar;
        w4bVar.b = 3000L;
        int i = svb.vj;
        nvb resourceProvider = eVar.getResourceProvider();
        dma dmaVar = new dma((byte) 12);
        dma dmaVar2 = new dma((byte) 13);
        int P = qwb.P(i, -1, 0, 0.0f, resourceProvider);
        dmaVar2.e(P, w4bVar);
        kwb w = qwb.w(101, w4bVar);
        w.c(i, -1, 0, 0.0f, resourceProvider);
        w.n = dmaVar;
        w.o = dmaVar2;
        w.m = false;
        w.g = P;
        x31 x31Var = new x31(eVar.getResourceProvider(), q, true, false);
        this.e = x31Var;
        x31Var.e(fg6.M0(2131744622, null));
        x31Var.b = new Runnable(this) { // from class: r4b
            public final /* synthetic */ s4b b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                s4b s4bVar = this.b;
                switch (b3) {
                    case 0:
                        s4bVar.a();
                        break;
                    default:
                        if (!s4bVar.n && !s4bVar.o && s4bVar.m) {
                            s4bVar.n = true;
                            ua uaVar = s4bVar.i;
                            if (uaVar != null) {
                                uaVar.a(s4bVar.k);
                            }
                            if (s4bVar.e != null) {
                                s4bVar.c.b();
                                break;
                            }
                        }
                        break;
                }
            }
        };
        x31Var.addView(w4bVar, n0f.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        x31Var.e.setPadding(ul.M(12.0f), ul.M(8.0f), ul.M(30.0f), ul.M(8.0f));
        t31Var.setButton(x31Var);
        z31 b3 = h41.b0(eVar).b(t31Var, -1);
        this.c = b3;
        b3.s = false;
        b3.k(true);
        b3.w = new Runnable(this) { // from class: r4b
            public final /* synthetic */ s4b b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b2;
                s4b s4bVar = this.b;
                switch (b32) {
                    case 0:
                        s4bVar.a();
                        break;
                    default:
                        if (!s4bVar.n && !s4bVar.o && s4bVar.m) {
                            s4bVar.n = true;
                            ua uaVar = s4bVar.i;
                            if (uaVar != null) {
                                uaVar.a(s4bVar.k);
                            }
                            if (s4bVar.e != null) {
                                s4bVar.c.b();
                                break;
                            }
                        }
                        break;
                }
            }
        };
        ul.r(r2);
        ul.f3(r2, 3000L);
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
