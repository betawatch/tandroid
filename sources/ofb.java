// default package

import android.content.Context;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class ofb {
    public final e a;
    public final long b;
    public final p51 c;
    public final j51 d;
    public final n51 e;
    public final sfb f;
    public int g;
    public long h;
    public va i;
    public final ArrayList j = new ArrayList();
    public final HashSet k = new HashSet();
    public final long l = System.currentTimeMillis();
    public boolean m = true;
    public boolean n;
    public boolean o;
    public final nfb p;

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Runnable, nfb] */
    public ofb(e eVar, long j) {
        final byte b = 1;
        final byte b2 = 0;
        ?? r2 = new Runnable(this) { // from class: nfb
            public final /* synthetic */ ofb b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                ofb ofbVar = this.b;
                switch (b3) {
                    case 0:
                        ofbVar.a();
                        break;
                    default:
                        if (!ofbVar.n && !ofbVar.o && ofbVar.m) {
                            ofbVar.n = true;
                            va vaVar = ofbVar.i;
                            if (vaVar != null) {
                                vaVar.a(ofbVar.k);
                            }
                            if (ofbVar.e != null) {
                                ofbVar.c.b();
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
        Context q = tfb.q(eVar);
        j51 j51Var = new j51(q, eVar.getResourceProvider());
        this.d = j51Var;
        j51Var.a.f(R.raw.stars_topup, 32, 32, null);
        sfb sfbVar = new sfb(q, eVar.getResourceProvider());
        this.f = sfbVar;
        sfbVar.b = 3000L;
        int i = fqd.pj;
        bqd resourceProvider = eVar.getResourceProvider();
        pfa pfaVar = new pfa((byte) 20);
        pfa pfaVar2 = new pfa((byte) 21);
        int P = hrd.P(i, -1, 0, 0.0f, resourceProvider);
        pfaVar2.d(P, sfbVar);
        brd w = hrd.w(101, sfbVar);
        w.c(i, -1, 0, 0.0f, resourceProvider);
        w.n = pfaVar;
        w.o = pfaVar2;
        w.m = false;
        w.g = P;
        n51 n51Var = new n51(eVar.getResourceProvider(), q, true, false);
        this.e = n51Var;
        n51Var.e(oo6.M0(2131744476, null));
        n51Var.b = new Runnable(this) { // from class: nfb
            public final /* synthetic */ ofb b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                ofb ofbVar = this.b;
                switch (b3) {
                    case 0:
                        ofbVar.a();
                        break;
                    default:
                        if (!ofbVar.n && !ofbVar.o && ofbVar.m) {
                            ofbVar.n = true;
                            va vaVar = ofbVar.i;
                            if (vaVar != null) {
                                vaVar.a(ofbVar.k);
                            }
                            if (ofbVar.e != null) {
                                ofbVar.c.b();
                                break;
                            }
                        }
                        break;
                }
            }
        };
        n51Var.addView(sfbVar, hyg.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        n51Var.e.setPadding(an.M(12.0f), an.M(8.0f), an.M(30.0f), an.M(8.0f));
        j51Var.setButton(n51Var);
        p51 b3 = w51.b0(eVar).b(j51Var, -1);
        this.c = b3;
        b3.s = false;
        b3.k(true);
        b3.w = new Runnable(this) { // from class: nfb
            public final /* synthetic */ ofb b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b2;
                ofb ofbVar = this.b;
                switch (b32) {
                    case 0:
                        ofbVar.a();
                        break;
                    default:
                        if (!ofbVar.n && !ofbVar.o && ofbVar.m) {
                            ofbVar.n = true;
                            va vaVar = ofbVar.i;
                            if (vaVar != null) {
                                vaVar.a(ofbVar.k);
                            }
                            if (ofbVar.e != null) {
                                ofbVar.c.b();
                                break;
                            }
                        }
                        break;
                }
            }
        };
        an.r(r2);
        an.i3(r2, 3000L);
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
