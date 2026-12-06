// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ax5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.User b;
    public final /* synthetic */ String c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ be9 h;

    public /* synthetic */ ax5(be9 be9Var, TLRPC.User user, String str, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.h = be9Var;
        this.b = user;
        this.c = str;
        this.d = z;
        this.e = z2;
        this.f = z3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i;
        nvb nvbVar;
        byte b = this.a;
        be9 be9Var = this.h;
        switch (b) {
            case 0:
                lx5 lx5Var = ((gx5) be9Var).c;
                jrb.b(lx5Var.getContext(), lx5Var.a, -lx5Var.W1, this.b, this.c, this.d, this.e, this.f, lx5Var.H0);
                break;
            case 1:
                ProfileActivity profileActivity = ((vy8) be9Var).f;
                Activity parentActivity = profileActivity.getParentActivity();
                i = ((e) profileActivity).currentAccount;
                long a = profileActivity.a();
                nvbVar = ((e) profileActivity).resourceProvider;
                jrb.b(parentActivity, i, a, this.b, this.c, this.d, this.e, this.f, nvbVar);
                break;
            default:
                oqa oqaVar = ((bpa) be9Var).f;
                jrb.b(oqaVar.getContext(), oqaVar.y1.getCurrentAccount(), oqaVar.m1, this.b, this.c, this.d, this.e, this.f, oqaVar.I1);
                break;
        }
    }
}
