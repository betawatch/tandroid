// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nw5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.User b;
    public final /* synthetic */ String c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ lc9 h;

    public /* synthetic */ nw5(lc9 lc9Var, TLRPC.User user, String str, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.h = lc9Var;
        this.b = user;
        this.c = str;
        this.d = z;
        this.e = z2;
        this.f = z3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i;
        stb stbVar;
        byte b = this.a;
        lc9 lc9Var = this.h;
        switch (b) {
            case 0:
                yw5 yw5Var = ((tw5) lc9Var).c;
                ppb.b(yw5Var.getContext(), yw5Var.a, -yw5Var.W1, this.b, this.c, this.d, this.e, this.f, yw5Var.H0);
                break;
            case 1:
                ProfileActivity profileActivity = ((gx8) lc9Var).e;
                Activity parentActivity = profileActivity.getParentActivity();
                i = ((e) profileActivity).currentAccount;
                long a = profileActivity.a();
                stbVar = ((e) profileActivity).resourceProvider;
                ppb.b(parentActivity, i, a, this.b, this.c, this.d, this.e, this.f, stbVar);
                break;
            default:
                uoa uoaVar = ((hna) lc9Var).f;
                ppb.b(uoaVar.getContext(), uoaVar.y1.getCurrentAccount(), uoaVar.m1, this.b, this.c, this.d, this.e, this.f, uoaVar.I1);
                break;
        }
    }
}
