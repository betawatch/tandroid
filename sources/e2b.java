// default package

import android.content.Context;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class e2b {
    public final e a;
    public final long b;
    public final h31 c;
    public final b31 d;
    public final f31 e;
    public final i2b f;
    public int g;
    public long h;
    public ra i;
    public final ArrayList j = new ArrayList();
    public final HashSet k = new HashSet();
    public final long l = System.currentTimeMillis();
    public boolean m = true;
    public boolean n;
    public boolean o;
    public final d2b p;

    /* JADX WARN: Type inference failed for: r2v0, types: [d2b, java.lang.Runnable] */
    public e2b(e eVar, long j) {
        final byte b = 1;
        final byte b2 = 0;
        ?? r2 = new Runnable(this) { // from class: d2b
            public final /* synthetic */ e2b b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                e2b e2bVar = this.b;
                switch (b3) {
                    case 0:
                        e2bVar.a();
                        break;
                    default:
                        if (!e2bVar.n && !e2bVar.o && e2bVar.m) {
                            e2bVar.n = true;
                            ra raVar = e2bVar.i;
                            if (raVar != null) {
                                raVar.a(e2bVar.k);
                            }
                            if (e2bVar.e != null) {
                                e2bVar.c.b();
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
        Context q = j2b.q(eVar);
        b31 b31Var = new b31(q, eVar.getResourceProvider());
        this.d = b31Var;
        b31Var.a.f(R.raw.stars_topup, 32, 32, null);
        i2b i2bVar = new i2b(q, eVar.getResourceProvider());
        this.f = i2bVar;
        i2bVar.b = 3000L;
        int i = etb.xj;
        atb resourceProvider = eVar.getResourceProvider();
        wka wkaVar = new wka((byte) 9);
        wka wkaVar2 = new wka((byte) 10);
        int P = cub.P(i, -1, 0, 0.0f, resourceProvider);
        wkaVar2.a(P, i2bVar);
        wtb w = cub.w(101, i2bVar);
        w.c(i, -1, 0, 0.0f, resourceProvider);
        w.n = wkaVar;
        w.o = wkaVar2;
        w.m = false;
        w.g = P;
        f31 f31Var = new f31(eVar.getResourceProvider(), q, true, false);
        this.e = f31Var;
        f31Var.e(ue6.M0(2131744667, null));
        f31Var.b = new Runnable(this) { // from class: d2b
            public final /* synthetic */ e2b b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                e2b e2bVar = this.b;
                switch (b3) {
                    case 0:
                        e2bVar.a();
                        break;
                    default:
                        if (!e2bVar.n && !e2bVar.o && e2bVar.m) {
                            e2bVar.n = true;
                            ra raVar = e2bVar.i;
                            if (raVar != null) {
                                raVar.a(e2bVar.k);
                            }
                            if (e2bVar.e != null) {
                                e2bVar.c.b();
                                break;
                            }
                        }
                        break;
                }
            }
        };
        f31Var.addView(i2bVar, vxe.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        f31Var.e.setPadding(gl.M(12.0f), gl.M(8.0f), gl.M(30.0f), gl.M(8.0f));
        b31Var.setButton(f31Var);
        h31 b3 = p31.b0(eVar).b(b31Var, -1);
        this.c = b3;
        b3.s = false;
        b3.k(true);
        b3.w = new Runnable(this) { // from class: d2b
            public final /* synthetic */ e2b b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b2;
                e2b e2bVar = this.b;
                switch (b32) {
                    case 0:
                        e2bVar.a();
                        break;
                    default:
                        if (!e2bVar.n && !e2bVar.o && e2bVar.m) {
                            e2bVar.n = true;
                            ra raVar = e2bVar.i;
                            if (raVar != null) {
                                raVar.a(e2bVar.k);
                            }
                            if (e2bVar.e != null) {
                                e2bVar.c.b();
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
