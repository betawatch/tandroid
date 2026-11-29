// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mu5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.User b;
    public final /* synthetic */ String c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ t99 h;

    public /* synthetic */ mu5(t99 t99Var, TLRPC.User user, String str, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.h = t99Var;
        this.b = user;
        this.c = str;
        this.d = z;
        this.e = z2;
        this.f = z3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i;
        wqb wqbVar;
        byte b = this.a;
        t99 t99Var = this.h;
        switch (b) {
            case 0:
                wu5 wu5Var = ((ru5) t99Var).c;
                tmb.b(wu5Var.getContext(), wu5Var.a, -wu5Var.a2, this.b, this.c, this.d, this.e, this.f, wu5Var.J0);
                break;
            case 1:
                ProfileActivity profileActivity = ((lu8) t99Var).e;
                Activity parentActivity = profileActivity.getParentActivity();
                i = ((e) profileActivity).currentAccount;
                long a = profileActivity.a();
                wqbVar = ((e) profileActivity).resourceProvider;
                tmb.b(parentActivity, i, a, this.b, this.c, this.d, this.e, this.f, wqbVar);
                break;
            default:
                zla zlaVar = ((mka) t99Var).f;
                tmb.b(zlaVar.getContext(), zlaVar.y1.getCurrentAccount(), zlaVar.m1, this.b, this.c, this.d, this.e, this.f, zlaVar.I1);
                break;
        }
    }
}
