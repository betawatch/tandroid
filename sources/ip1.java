// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ip1 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ yx1 b;
    public final /* synthetic */ pq7 c;
    public final /* synthetic */ CharSequence d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ ip1(yx1 yx1Var, pq7 pq7Var, CharSequence charSequence, boolean z) {
        this.b = yx1Var;
        this.c = pq7Var;
        this.d = charSequence;
        this.e = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.I9(this.d, this.c, this.e);
                break;
            default:
                yx1 yx1Var = this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yx1Var.Ma, yx1Var.getParentActivity());
                String M0 = xo6.M0(R.string.AppName, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                String M02 = xo6.M0(2131747393, null);
                pq7 pq7Var = this.c;
                alertDialog$Builder.j(M02, new vh((e) yx1Var, (f38) pq7Var, this.d, this.e, (byte) 1));
                alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                efVar.X = xo6.M0(2131745244, null);
                yx1Var.showDialog(efVar);
                pq7Var.E2 = 0;
                pq7.f1().edit().putInt("secretWebpage2", pq7Var.E2).commit();
                break;
        }
    }

    public /* synthetic */ ip1(yx1 yx1Var, CharSequence charSequence, pq7 pq7Var, boolean z) {
        this.b = yx1Var;
        this.d = charSequence;
        this.c = pq7Var;
        this.e = z;
    }
}
