// default package

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class u75 implements qjf {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ TLObject g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    public /* synthetic */ u75(e85 e85Var, k75 k75Var, kvd kvdVar, x1d x1dVar, String str, byte[] bArr, long j, int i) {
        this.d = e85Var;
        this.e = k75Var;
        this.f = kvdVar;
        this.g = x1dVar;
        this.h = str;
        this.i = bArr;
        this.c = j;
        this.b = i;
    }

    @Override // qjf
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                e85 e85Var = (e85) this.d;
                k75 k75Var = (k75) this.e;
                kvd kvdVar = (kvd) this.f;
                x1d x1dVar = (x1d) this.g;
                String str = (String) this.h;
                byte[] bArr = (byte[]) this.i;
                long j = this.c;
                int i = this.b;
                z55 z55Var = (z55) obj;
                String str2 = (String) obj2;
                e85Var.getClass();
                if (z55Var != null && str2 == null) {
                    z55 b = z55Var.b();
                    Utilities.e.b(new it0(e85Var, kvdVar, x1dVar, b, str, bArr, new de2(b, k75Var, (byte) 25), j, i));
                    break;
                } else {
                    e85Var.h = false;
                    if (str2 == null) {
                        str2 = "Recovery phrase is unavailable";
                    }
                    k75Var.a(null, str2);
                    break;
                }
            default:
                bta btaVar = (bta) this.d;
                npa npaVar = (npa) this.e;
                c cVar = (c) this.f;
                int i2 = this.b;
                long j2 = this.c;
                kxc kxcVar = (kxc) this.g;
                lo2 lo2Var = (lo2) this.h;
                rq6 rq6Var = (rq6) this.i;
                ird irdVar = (ird) obj;
                bvb bvbVar = (bvb) obj2;
                if (irdVar != null) {
                    if (cVar.C() >= irdVar.amount) {
                        cVar.j(rd7.w1(i2).b2(Long.valueOf(j2)), cVar.g(kxcVar), irdVar, new qe9(btaVar, npaVar, (byte) 15), new tg1(btaVar, lo2Var, kxcVar, rq6Var, i2, j2));
                        break;
                    } else {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, btaVar.K0, btaVar.getContext());
                        alertDialog$Builder.a.V = md6.M0(2131742409, null);
                        alertDialog$Builder.a.X = md6.V(null, null, 2131742408, c.t(irdVar.amount, false));
                        alertDialog$Builder.g(md6.M0(2131742407, null), null);
                        alertDialog$Builder.j(md6.M0(2131742251, null), new ri(btaVar, i2, (byte) 22));
                        alertDialog$Builder.o();
                        npaVar.run();
                        break;
                    }
                } else {
                    btaVar.U0().f0(bvbVar, false);
                    npaVar.run();
                    break;
                }
        }
    }

    public /* synthetic */ u75(bta btaVar, npa npaVar, c cVar, int i, long j, kxc kxcVar, lo2 lo2Var, rq6 rq6Var) {
        this.d = btaVar;
        this.e = npaVar;
        this.f = cVar;
        this.b = i;
        this.c = j;
        this.g = kxcVar;
        this.h = lo2Var;
        this.i = rq6Var;
    }
}
