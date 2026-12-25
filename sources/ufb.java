// default package

import android.content.Context;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class ufb {
    public final e a;
    public final long b;
    public final u51 c;
    public final o51 d;
    public final s51 e;
    public final yfb f;
    public int g;
    public long h;
    public va i;
    public final ArrayList j = new ArrayList();
    public final HashSet k = new HashSet();
    public final long l = System.currentTimeMillis();
    public boolean m = true;
    public boolean n;
    public boolean o;
    public final tfb p;

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Runnable, tfb] */
    public ufb(e eVar, long j) {
        final byte b = 1;
        final byte b2 = 0;
        ?? r2 = new Runnable(this) { // from class: tfb
            public final /* synthetic */ ufb b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                ufb ufbVar = this.b;
                switch (b3) {
                    case 0:
                        ufbVar.a();
                        break;
                    default:
                        if (!ufbVar.n && !ufbVar.o && ufbVar.m) {
                            ufbVar.n = true;
                            va vaVar = ufbVar.i;
                            if (vaVar != null) {
                                vaVar.a(ufbVar.k);
                            }
                            if (ufbVar.e != null) {
                                ufbVar.c.b();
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
        Context q = zfb.q(eVar);
        o51 o51Var = new o51(q, eVar.getResourceProvider());
        this.d = o51Var;
        o51Var.a.f(R.raw.stars_topup, 32, 32, null);
        yfb yfbVar = new yfb(q, eVar.getResourceProvider());
        this.f = yfbVar;
        yfbVar.b = 3000L;
        int i = d7c.pj;
        z6c resourceProvider = eVar.getResourceProvider();
        wfa wfaVar = new wfa((byte) 20);
        wfa wfaVar2 = new wfa((byte) 21);
        int P = f8c.P(i, -1, 0, 0.0f, resourceProvider);
        wfaVar2.a(P, yfbVar);
        z7c w = f8c.w(101, yfbVar);
        w.c(i, -1, 0, 0.0f, resourceProvider);
        w.n = wfaVar;
        w.o = wfaVar2;
        w.m = false;
        w.g = P;
        s51 s51Var = new s51(eVar.getResourceProvider(), q, true, false);
        this.e = s51Var;
        s51Var.e(uo6.M0(2131744476, null));
        s51Var.b = new Runnable(this) { // from class: tfb
            public final /* synthetic */ ufb b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                ufb ufbVar = this.b;
                switch (b3) {
                    case 0:
                        ufbVar.a();
                        break;
                    default:
                        if (!ufbVar.n && !ufbVar.o && ufbVar.m) {
                            ufbVar.n = true;
                            va vaVar = ufbVar.i;
                            if (vaVar != null) {
                                vaVar.a(ufbVar.k);
                            }
                            if (ufbVar.e != null) {
                                ufbVar.c.b();
                                break;
                            }
                        }
                        break;
                }
            }
        };
        s51Var.addView(yfbVar, eff.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        s51Var.e.setPadding(cn.M(12.0f), cn.M(8.0f), cn.M(30.0f), cn.M(8.0f));
        o51Var.setButton(s51Var);
        u51 b3 = b61.b0(eVar).b(o51Var, -1);
        this.c = b3;
        b3.s = false;
        b3.k(true);
        b3.w = new Runnable(this) { // from class: tfb
            public final /* synthetic */ ufb b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b2;
                ufb ufbVar = this.b;
                switch (b32) {
                    case 0:
                        ufbVar.a();
                        break;
                    default:
                        if (!ufbVar.n && !ufbVar.o && ufbVar.m) {
                            ufbVar.n = true;
                            va vaVar = ufbVar.i;
                            if (vaVar != null) {
                                vaVar.a(ufbVar.k);
                            }
                            if (ufbVar.e != null) {
                                ufbVar.c.b();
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
