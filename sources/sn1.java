// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class sn1 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ yv1 b;
    public final /* synthetic */ mk7 c;
    public final /* synthetic */ CharSequence d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ sn1(yv1 yv1Var, mk7 mk7Var, CharSequence charSequence, boolean z) {
        this.b = yv1Var;
        this.c = mk7Var;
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
                String M0 = fj6.M0(R.string.AppName, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                String M02 = fj6.M0(2131747363, null);
                mk7 mk7Var = this.c;
                alertDialog$Builder.j(M02, new rh((e) yv1Var, (ax7) mk7Var, this.d, this.e, (byte) 1));
                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                zeVar.X = fj6.M0(2131745214, null);
                yv1Var.showDialog(zeVar);
                mk7Var.E2 = 0;
                mk7.g1().edit().putInt("secretWebpage2", mk7Var.E2).commit();
                break;
        }
    }

    public /* synthetic */ sn1(yv1 yv1Var, CharSequence charSequence, mk7 mk7Var, boolean z) {
        this.b = yv1Var;
        this.d = charSequence;
        this.c = mk7Var;
        this.e = z;
    }
}
