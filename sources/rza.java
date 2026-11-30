// default package

import android.content.Context;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class rza {
    public final e a;
    public final long b;
    public final w21 c;
    public final q21 d;
    public final u21 e;
    public final vza f;
    public int g;
    public long h;
    public ra i;
    public final ArrayList j = new ArrayList();
    public final HashSet k = new HashSet();
    public final long l = System.currentTimeMillis();
    public boolean m = true;
    public boolean n;
    public boolean o;
    public final qza p;

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Runnable, qza] */
    public rza(e eVar, long j) {
        final byte b = 1;
        final byte b2 = 0;
        ?? r2 = new Runnable(this) { // from class: qza
            public final /* synthetic */ rza b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                rza rzaVar = this.b;
                switch (b3) {
                    case 0:
                        rzaVar.a();
                        break;
                    default:
                        if (!rzaVar.n && !rzaVar.o && rzaVar.m) {
                            rzaVar.n = true;
                            ra raVar = rzaVar.i;
                            if (raVar != null) {
                                raVar.a(rzaVar.k);
                            }
                            if (rzaVar.e != null) {
                                rzaVar.c.b();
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
        Context q = wza.q(eVar);
        q21 q21Var = new q21(q, eVar.getResourceProvider());
        this.d = q21Var;
        q21Var.a.f(R.raw.stars_topup, 32, 32, null);
        vza vzaVar = new vza(q, eVar.getResourceProvider());
        this.f = vzaVar;
        vzaVar.b = 3000L;
        int i = pqb.xj;
        kqb resourceProvider = eVar.getResourceProvider();
        eu9 eu9Var = new eu9((byte) 28);
        eu9 eu9Var2 = new eu9((byte) 29);
        int P = nrb.P(i, -1, 0, 0.0f, resourceProvider);
        eu9Var2.d(P, vzaVar);
        hrb w = nrb.w(101, vzaVar);
        w.c(i, -1, 0, 0.0f, resourceProvider);
        w.n = eu9Var;
        w.o = eu9Var2;
        w.m = false;
        w.g = P;
        u21 u21Var = new u21(eVar.getResourceProvider(), q, true, false);
        this.e = u21Var;
        u21Var.e(sc6.M0(2131744672, null));
        u21Var.b = new Runnable(this) { // from class: qza
            public final /* synthetic */ rza b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                rza rzaVar = this.b;
                switch (b3) {
                    case 0:
                        rzaVar.a();
                        break;
                    default:
                        if (!rzaVar.n && !rzaVar.o && rzaVar.m) {
                            rzaVar.n = true;
                            ra raVar = rzaVar.i;
                            if (raVar != null) {
                                raVar.a(rzaVar.k);
                            }
                            if (rzaVar.e != null) {
                                rzaVar.c.b();
                                break;
                            }
                        }
                        break;
                }
            }
        };
        u21Var.addView(vzaVar, que.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        u21Var.e.setPadding(gl.M(12.0f), gl.M(8.0f), gl.M(30.0f), gl.M(8.0f));
        q21Var.setButton(u21Var);
        w21 b3 = e31.b0(eVar).b(q21Var, -1);
        this.c = b3;
        b3.s = false;
        b3.k(true);
        b3.w = new Runnable(this) { // from class: qza
            public final /* synthetic */ rza b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b2;
                rza rzaVar = this.b;
                switch (b32) {
                    case 0:
                        rzaVar.a();
                        break;
                    default:
                        if (!rzaVar.n && !rzaVar.o && rzaVar.m) {
                            rzaVar.n = true;
                            ra raVar = rzaVar.i;
                            if (raVar != null) {
                                raVar.a(rzaVar.k);
                            }
                            if (rzaVar.e != null) {
                                rzaVar.c.b();
                                break;
                            }
                        }
                        break;
                }
            }
        };
        gl.r(r2);
        gl.e3(r2, 3000L);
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
