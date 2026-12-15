// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bz5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.User b;
    public final /* synthetic */ String c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ cg9 h;

    public /* synthetic */ bz5(cg9 cg9Var, TLRPC.User user, String str, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.h = cg9Var;
        this.b = user;
        this.c = str;
        this.d = z;
        this.e = z2;
        this.f = z3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i;
        yxb yxbVar;
        byte b = this.a;
        cg9 cg9Var = this.h;
        switch (b) {
            case 0:
                lz5 lz5Var = ((gz5) cg9Var).c;
                ttb.b(lz5Var.getContext(), lz5Var.a, -lz5Var.W1, this.b, this.c, this.d, this.e, this.f, lz5Var.H0);
                break;
            case 1:
                ProfileActivity profileActivity = ((y09) cg9Var).f;
                Activity parentActivity = profileActivity.getParentActivity();
                i = ((e) profileActivity).currentAccount;
                long a = profileActivity.a();
                yxbVar = ((e) profileActivity).resourceProvider;
                ttb.b(parentActivity, i, a, this.b, this.c, this.d, this.e, this.f, yxbVar);
                break;
            default:
                qsa qsaVar = ((cra) cg9Var).f;
                ttb.b(qsaVar.getContext(), qsaVar.y1.getCurrentAccount(), qsaVar.m1, this.b, this.c, this.d, this.e, this.f, qsaVar.I1);
                break;
        }
    }
}
