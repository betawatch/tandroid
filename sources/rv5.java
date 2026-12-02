// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rv5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.User b;
    public final /* synthetic */ String c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ tb9 h;

    public /* synthetic */ rv5(tb9 tb9Var, TLRPC.User user, String str, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.h = tb9Var;
        this.b = user;
        this.c = str;
        this.d = z;
        this.e = z2;
        this.f = z3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i;
        atb atbVar;
        byte b = this.a;
        tb9 tb9Var = this.h;
        switch (b) {
            case 0:
                cw5 cw5Var = ((xv5) tb9Var).c;
                wob.b(cw5Var.getContext(), cw5Var.a, -cw5Var.W1, this.b, this.c, this.d, this.e, this.f, cw5Var.H0);
                break;
            case 1:
                ProfileActivity profileActivity = ((pw8) tb9Var).e;
                Activity parentActivity = profileActivity.getParentActivity();
                i = ((e) profileActivity).currentAccount;
                long a = profileActivity.a();
                atbVar = ((e) profileActivity).resourceProvider;
                wob.b(parentActivity, i, a, this.b, this.c, this.d, this.e, this.f, atbVar);
                break;
            default:
                foa foaVar = ((rma) tb9Var).f;
                wob.b(foaVar.getContext(), foaVar.y1.getCurrentAccount(), foaVar.m1, this.b, this.c, this.d, this.e, this.f, foaVar.I1);
                break;
        }
    }
}
