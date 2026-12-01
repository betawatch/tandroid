// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sv5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.User b;
    public final /* synthetic */ String c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ sb9 h;

    public /* synthetic */ sv5(sb9 sb9Var, TLRPC.User user, String str, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.h = sb9Var;
        this.b = user;
        this.c = str;
        this.d = z;
        this.e = z2;
        this.f = z3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i;
        ysb ysbVar;
        byte b = this.a;
        sb9 sb9Var = this.h;
        switch (b) {
            case 0:
                dw5 dw5Var = ((yv5) sb9Var).c;
                vob.b(dw5Var.getContext(), dw5Var.a, -dw5Var.W1, this.b, this.c, this.d, this.e, this.f, dw5Var.H0);
                break;
            case 1:
                ProfileActivity profileActivity = ((ow8) sb9Var).e;
                Activity parentActivity = profileActivity.getParentActivity();
                i = ((e) profileActivity).currentAccount;
                long a = profileActivity.a();
                ysbVar = ((e) profileActivity).resourceProvider;
                vob.b(parentActivity, i, a, this.b, this.c, this.d, this.e, this.f, ysbVar);
                break;
            default:
                eoa eoaVar = ((rma) sb9Var).f;
                vob.b(eoaVar.getContext(), eoaVar.y1.getCurrentAccount(), eoaVar.m1, this.b, this.c, this.d, this.e, this.f, eoaVar.I1);
                break;
        }
    }
}
