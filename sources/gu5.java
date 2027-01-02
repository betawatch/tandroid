// default package

import android.app.Activity;
import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class gu5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w8d b;
    public final /* synthetic */ String c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ z79 h;

    public /* synthetic */ gu5(z79 z79Var, w8d w8dVar, String str, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.h = z79Var;
        this.b = w8dVar;
        this.c = str;
        this.d = z;
        this.e = z2;
        this.f = z3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i;
        ave aveVar;
        byte b = this.a;
        z79 z79Var = this.h;
        switch (b) {
            case 0:
                ou5 ou5Var = ((ju5) z79Var).c;
                xqe.b(ou5Var.getContext(), ou5Var.a, -ou5Var.Z1, this.b, this.c, this.d, this.e, this.f, ou5Var.K0);
                break;
            case 1:
                ProfileActivity profileActivity = ((qt8) z79Var).e;
                Activity parentActivity = profileActivity.getParentActivity();
                i = ((e) profileActivity).currentAccount;
                long a = profileActivity.a();
                aveVar = ((e) profileActivity).resourceProvider;
                xqe.b(parentActivity, i, a, this.b, this.c, this.d, this.e, this.f, aveVar);
                break;
            default:
                yga ygaVar = ((wfa) z79Var).f;
                xqe.b(ygaVar.getContext(), ygaVar.k1.getCurrentAccount(), ygaVar.c1, this.b, this.c, this.d, this.e, this.f, ygaVar.u1);
                break;
        }
    }
}
