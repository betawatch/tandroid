// default package

import android.content.Context;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class iva {
    public final e a;
    public final long b;
    public final w31 c;
    public final q31 d;
    public final u31 e;
    public final mva f;
    public int g;
    public long h;
    public va i;
    public final ArrayList j = new ArrayList();
    public final HashSet k = new HashSet();
    public final long l = System.currentTimeMillis();
    public boolean m = true;
    public boolean n;
    public boolean o;
    public final hva p;

    /* JADX WARN: Type inference failed for: r2v0, types: [hva, java.lang.Runnable] */
    public iva(e eVar, long j) {
        final byte b = 1;
        final byte b2 = 0;
        ?? r2 = new Runnable(this) { // from class: hva
            public final /* synthetic */ iva b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                iva ivaVar = this.b;
                switch (b3) {
                    case 0:
                        ivaVar.a();
                        break;
                    default:
                        if (!ivaVar.n && !ivaVar.o && ivaVar.m) {
                            ivaVar.n = true;
                            va vaVar = ivaVar.i;
                            if (vaVar != null) {
                                vaVar.a(ivaVar.k);
                            }
                            if (ivaVar.e != null) {
                                ivaVar.c.b();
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
        Context q = nva.q(eVar);
        q31 q31Var = new q31(q, eVar.getResourceProvider());
        this.d = q31Var;
        q31Var.a.f(R.raw.stars_topup, 32, 32, null);
        mva mvaVar = new mva(q, eVar.getResourceProvider());
        this.f = mvaVar;
        mvaVar.b = 3000L;
        int i = eve.pj;
        ave resourceProvider = eVar.getResourceProvider();
        d7a d7aVar = new d7a((byte) 19);
        d7a d7aVar2 = new d7a((byte) 20);
        int P = fwe.P(i, -1, 0, 0.0f, resourceProvider);
        d7aVar2.a(P, mvaVar);
        zve w = fwe.w(101, mvaVar);
        w.c(i, -1, 0, 0.0f, resourceProvider);
        w.n = d7aVar;
        w.o = d7aVar2;
        w.m = false;
        w.g = P;
        u31 u31Var = new u31(eVar.getResourceProvider(), q, true, false);
        this.e = u31Var;
        u31Var.e(md6.M0(2131744437, null));
        u31Var.b = new Runnable(this) { // from class: hva
            public final /* synthetic */ iva b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                iva ivaVar = this.b;
                switch (b3) {
                    case 0:
                        ivaVar.a();
                        break;
                    default:
                        if (!ivaVar.n && !ivaVar.o && ivaVar.m) {
                            ivaVar.n = true;
                            va vaVar = ivaVar.i;
                            if (vaVar != null) {
                                vaVar.a(ivaVar.k);
                            }
                            if (ivaVar.e != null) {
                                ivaVar.c.b();
                                break;
                            }
                        }
                        break;
                }
            }
        };
        u31Var.addView(mvaVar, f2i.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        u31Var.e.setPadding(pm.M(12.0f), pm.M(8.0f), pm.M(30.0f), pm.M(8.0f));
        q31Var.setButton(u31Var);
        w31 b3 = d41.b0(eVar).b(q31Var, -1);
        this.c = b3;
        b3.s = false;
        b3.k(true);
        b3.w = new Runnable(this) { // from class: hva
            public final /* synthetic */ iva b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b2;
                iva ivaVar = this.b;
                switch (b32) {
                    case 0:
                        ivaVar.a();
                        break;
                    default:
                        if (!ivaVar.n && !ivaVar.o && ivaVar.m) {
                            ivaVar.n = true;
                            va vaVar = ivaVar.i;
                            if (vaVar != null) {
                                vaVar.a(ivaVar.k);
                            }
                            if (ivaVar.e != null) {
                                ivaVar.c.b();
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
