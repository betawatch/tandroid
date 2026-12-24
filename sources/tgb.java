// default package

import android.content.Context;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class tgb {
    public final e a;
    public final long b;
    public final w51 c;
    public final q51 d;
    public final u51 e;
    public final xgb f;
    public int g;
    public long h;
    public va i;
    public final ArrayList j = new ArrayList();
    public final HashSet k = new HashSet();
    public final long l = System.currentTimeMillis();
    public boolean m = true;
    public boolean n;
    public boolean o;
    public final sgb p;

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Runnable, sgb] */
    public tgb(e eVar, long j) {
        final byte b = 1;
        final byte b2 = 0;
        ?? r2 = new Runnable(this) { // from class: sgb
            public final /* synthetic */ tgb b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                tgb tgbVar = this.b;
                switch (b3) {
                    case 0:
                        tgbVar.a();
                        break;
                    default:
                        if (!tgbVar.n && !tgbVar.o && tgbVar.m) {
                            tgbVar.n = true;
                            va vaVar = tgbVar.i;
                            if (vaVar != null) {
                                vaVar.a(tgbVar.k);
                            }
                            if (tgbVar.e != null) {
                                tgbVar.c.b();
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
        Context q = ygb.q(eVar);
        q51 q51Var = new q51(q, eVar.getResourceProvider());
        this.d = q51Var;
        q51Var.a.f(R.raw.stars_topup, 32, 32, null);
        xgb xgbVar = new xgb(q, eVar.getResourceProvider());
        this.f = xgbVar;
        xgbVar.b = 3000L;
        int i = l8c.pj;
        h8c resourceProvider = eVar.getResourceProvider();
        vga vgaVar = new vga((byte) 20);
        vga vgaVar2 = new vga((byte) 21);
        int P = n9c.P(i, -1, 0, 0.0f, resourceProvider);
        vgaVar2.d(P, xgbVar);
        h9c w = n9c.w(101, xgbVar);
        w.c(i, -1, 0, 0.0f, resourceProvider);
        w.n = vgaVar;
        w.o = vgaVar2;
        w.m = false;
        w.g = P;
        u51 u51Var = new u51(eVar.getResourceProvider(), q, true, false);
        this.e = u51Var;
        u51Var.e(xo6.M0(2131744473, null));
        u51Var.b = new Runnable(this) { // from class: sgb
            public final /* synthetic */ tgb b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                tgb tgbVar = this.b;
                switch (b3) {
                    case 0:
                        tgbVar.a();
                        break;
                    default:
                        if (!tgbVar.n && !tgbVar.o && tgbVar.m) {
                            tgbVar.n = true;
                            va vaVar = tgbVar.i;
                            if (vaVar != null) {
                                vaVar.a(tgbVar.k);
                            }
                            if (tgbVar.e != null) {
                                tgbVar.c.b();
                                break;
                            }
                        }
                        break;
                }
            }
        };
        u51Var.addView(xgbVar, mgf.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        u51Var.e.setPadding(cn.M(12.0f), cn.M(8.0f), cn.M(30.0f), cn.M(8.0f));
        q51Var.setButton(u51Var);
        w51 b3 = d61.b0(eVar).b(q51Var, -1);
        this.c = b3;
        b3.s = false;
        b3.k(true);
        b3.w = new Runnable(this) { // from class: sgb
            public final /* synthetic */ tgb b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b2;
                tgb tgbVar = this.b;
                switch (b32) {
                    case 0:
                        tgbVar.a();
                        break;
                    default:
                        if (!tgbVar.n && !tgbVar.o && tgbVar.m) {
                            tgbVar.n = true;
                            va vaVar = tgbVar.i;
                            if (vaVar != null) {
                                vaVar.a(tgbVar.k);
                            }
                            if (tgbVar.e != null) {
                                tgbVar.c.b();
                                break;
                            }
                        }
                        break;
                }
            }
        };
        cn.r(r2);
        cn.h3(r2, 3000L);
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
