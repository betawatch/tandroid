// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rn1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ yv1 b;
    public final /* synthetic */ gj7 c;
    public final /* synthetic */ CharSequence d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ rn1(yv1 yv1Var, gj7 gj7Var, CharSequence charSequence, boolean z) {
        this.b = yv1Var;
        this.c = gj7Var;
        this.d = charSequence;
        this.e = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.M9(this.d, this.c, this.e);
                break;
            default:
                yv1 yv1Var = this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yv1Var.Na, yv1Var.getParentActivity());
                String M0 = ki6.M0(R.string.AppName, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                String M02 = ki6.M0(2131747396, null);
                gj7 gj7Var = this.c;
                alertDialog$Builder.j(M02, new rh((e) yv1Var, (uv7) gj7Var, this.d, this.e, (byte) 1));
                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                zeVar.X = ki6.M0(2131745247, null);
                yv1Var.showDialog(zeVar);
                gj7Var.E2 = 0;
                gj7.g1().edit().putInt("secretWebpage2", gj7Var.E2).commit();
                break;
        }
    }

    public /* synthetic */ rn1(yv1 yv1Var, CharSequence charSequence, gj7 gj7Var, boolean z) {
        this.b = yv1Var;
        this.d = charSequence;
        this.c = gj7Var;
        this.e = z;
    }
}
