// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lw5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.User b;
    public final /* synthetic */ String c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ kc9 h;

    public /* synthetic */ lw5(kc9 kc9Var, TLRPC.User user, String str, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.h = kc9Var;
        this.b = user;
        this.c = str;
        this.d = z;
        this.e = z2;
        this.f = z3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i;
        rtb rtbVar;
        byte b = this.a;
        kc9 kc9Var = this.h;
        switch (b) {
            case 0:
                ww5 ww5Var = ((rw5) kc9Var).c;
                opb.b(ww5Var.getContext(), ww5Var.a, -ww5Var.W1, this.b, this.c, this.d, this.e, this.f, ww5Var.H0);
                break;
            case 1:
                ProfileActivity profileActivity = ((fx8) kc9Var).e;
                Activity parentActivity = profileActivity.getParentActivity();
                i = ((e) profileActivity).currentAccount;
                long a = profileActivity.a();
                rtbVar = ((e) profileActivity).resourceProvider;
                opb.b(parentActivity, i, a, this.b, this.c, this.d, this.e, this.f, rtbVar);
                break;
            default:
                toa toaVar = ((fna) kc9Var).f;
                opb.b(toaVar.getContext(), toaVar.y1.getCurrentAccount(), toaVar.m1, this.b, this.c, this.d, this.e, this.f, toaVar.I1);
                break;
        }
    }
}
