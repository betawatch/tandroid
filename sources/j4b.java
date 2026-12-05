// default package

import android.content.Context;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class j4b {
    public final e a;
    public final long b;
    public final u31 c;
    public final o31 d;
    public final s31 e;
    public final n4b f;
    public int g;
    public long h;
    public sa i;
    public final ArrayList j = new ArrayList();
    public final HashSet k = new HashSet();
    public final long l = System.currentTimeMillis();
    public boolean m = true;
    public boolean n;
    public boolean o;
    public final i4b p;

    /* JADX WARN: Type inference failed for: r2v0, types: [i4b, java.lang.Runnable] */
    public j4b(e eVar, long j) {
        final byte b = 1;
        final byte b2 = 0;
        ?? r2 = new Runnable(this) { // from class: i4b
            public final /* synthetic */ j4b b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                j4b j4bVar = this.b;
                switch (b3) {
                    case 0:
                        j4bVar.a();
                        break;
                    default:
                        if (!j4bVar.n && !j4bVar.o && j4bVar.m) {
                            j4bVar.n = true;
                            sa saVar = j4bVar.i;
                            if (saVar != null) {
                                saVar.a(j4bVar.k);
                            }
                            if (j4bVar.e != null) {
                                j4bVar.c.b();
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
        Context q = o4b.q(eVar);
        o31 o31Var = new o31(q, eVar.getResourceProvider());
        this.d = o31Var;
        o31Var.a.f(R.raw.stars_topup, 32, 32, null);
        n4b n4bVar = new n4b(q, eVar.getResourceProvider());
        this.f = n4bVar;
        n4bVar.b = 3000L;
        int i = lvb.xj;
        hvb resourceProvider = eVar.getResourceProvider();
        rla rlaVar = new rla((byte) 13);
        rla rlaVar2 = new rla((byte) 14);
        int P = jwb.P(i, -1, 0, 0.0f, resourceProvider);
        rlaVar2.e(P, n4bVar);
        dwb w = jwb.w(101, n4bVar);
        w.c(i, -1, 0, 0.0f, resourceProvider);
        w.n = rlaVar;
        w.o = rlaVar2;
        w.m = false;
        w.g = P;
        s31 s31Var = new s31(eVar.getResourceProvider(), q, true, false);
        this.e = s31Var;
        s31Var.e(ag6.M0(2131744621, null));
        s31Var.b = new Runnable(this) { // from class: i4b
            public final /* synthetic */ j4b b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                j4b j4bVar = this.b;
                switch (b3) {
                    case 0:
                        j4bVar.a();
                        break;
                    default:
                        if (!j4bVar.n && !j4bVar.o && j4bVar.m) {
                            j4bVar.n = true;
                            sa saVar = j4bVar.i;
                            if (saVar != null) {
                                saVar.a(j4bVar.k);
                            }
                            if (j4bVar.e != null) {
                                j4bVar.c.b();
                                break;
                            }
                        }
                        break;
                }
            }
        };
        s31Var.addView(n4bVar, j0f.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        s31Var.e.setPadding(pl.M(12.0f), pl.M(8.0f), pl.M(30.0f), pl.M(8.0f));
        o31Var.setButton(s31Var);
        u31 b3 = c41.b0(eVar).b(o31Var, -1);
        this.c = b3;
        b3.s = false;
        b3.k(true);
        b3.w = new Runnable(this) { // from class: i4b
            public final /* synthetic */ j4b b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b2;
                j4b j4bVar = this.b;
                switch (b32) {
                    case 0:
                        j4bVar.a();
                        break;
                    default:
                        if (!j4bVar.n && !j4bVar.o && j4bVar.m) {
                            j4bVar.n = true;
                            sa saVar = j4bVar.i;
                            if (saVar != null) {
                                saVar.a(j4bVar.k);
                            }
                            if (j4bVar.e != null) {
                                j4bVar.c.b();
                                break;
                            }
                        }
                        break;
                }
            }
        };
        pl.r(r2);
        pl.f3(r2, 3000L);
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
