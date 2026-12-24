// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pz5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.User b;
    public final /* synthetic */ String c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ ai9 h;

    public /* synthetic */ pz5(ai9 ai9Var, TLRPC.User user, String str, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.h = ai9Var;
        this.b = user;
        this.c = str;
        this.d = z;
        this.e = z2;
        this.f = z3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i;
        k0c k0cVar;
        byte b = this.a;
        ai9 ai9Var = this.h;
        switch (b) {
            case 0:
                a06 a06Var = ((vz5) ai9Var).c;
                gwb.b(a06Var.getContext(), a06Var.a, -a06Var.W1, this.b, this.c, this.d, this.e, this.f, a06Var.H0);
                break;
            case 1:
                ProfileActivity profileActivity = ((n29) ai9Var).e;
                Activity parentActivity = profileActivity.getParentActivity();
                i = ((e) profileActivity).currentAccount;
                long a = profileActivity.a();
                k0cVar = ((e) profileActivity).resourceProvider;
                gwb.b(parentActivity, i, a, this.b, this.c, this.d, this.e, this.f, k0cVar);
                break;
            default:
                kua kuaVar = ((ysa) ai9Var).f;
                gwb.b(kuaVar.getContext(), kuaVar.h1.getCurrentAccount(), kuaVar.Z0, this.b, this.c, this.d, this.e, this.f, kuaVar.r1);
                break;
        }
    }
}
