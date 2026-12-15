// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cz5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.User b;
    public final /* synthetic */ String c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ dg9 h;

    public /* synthetic */ cz5(dg9 dg9Var, TLRPC.User user, String str, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.h = dg9Var;
        this.b = user;
        this.c = str;
        this.d = z;
        this.e = z2;
        this.f = z3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i;
        ayb aybVar;
        byte b = this.a;
        dg9 dg9Var = this.h;
        switch (b) {
            case 0:
                mz5 mz5Var = ((hz5) dg9Var).c;
                wtb.b(mz5Var.getContext(), mz5Var.a, -mz5Var.W1, this.b, this.c, this.d, this.e, this.f, mz5Var.H0);
                break;
            case 1:
                ProfileActivity profileActivity = ((z09) dg9Var).f;
                Activity parentActivity = profileActivity.getParentActivity();
                i = ((e) profileActivity).currentAccount;
                long a = profileActivity.a();
                aybVar = ((e) profileActivity).resourceProvider;
                wtb.b(parentActivity, i, a, this.b, this.c, this.d, this.e, this.f, aybVar);
                break;
            default:
                rsa rsaVar = ((dra) dg9Var).f;
                wtb.b(rsaVar.getContext(), rsaVar.y1.getCurrentAccount(), rsaVar.m1, this.b, this.c, this.d, this.e, this.f, rsaVar.I1);
                break;
        }
    }
}
