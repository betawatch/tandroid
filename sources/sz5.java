// default package

import android.app.Activity;
import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sz5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qzc b;
    public final /* synthetic */ String c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ jf9 h;

    public /* synthetic */ sz5(jf9 jf9Var, qzc qzcVar, String str, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.h = jf9Var;
        this.b = qzcVar;
        this.c = str;
        this.d = z;
        this.e = z2;
        this.f = z3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i;
        wie wieVar;
        byte b = this.a;
        jf9 jf9Var = this.h;
        switch (b) {
            case 0:
                b06 b06Var = ((wz5) jf9Var).c;
                tee.b(b06Var.getContext(), b06Var.a, -b06Var.Z1, this.b, this.c, this.d, this.e, this.f, b06Var.K0);
                break;
            case 1:
                ProfileActivity profileActivity = ((i09) jf9Var).e;
                Activity parentActivity = profileActivity.getParentActivity();
                i = ((e) profileActivity).currentAccount;
                long a = profileActivity.a();
                wieVar = ((e) profileActivity).resourceProvider;
                tee.b(parentActivity, i, a, this.b, this.c, this.d, this.e, this.f, wieVar);
                break;
            default:
                uqa uqaVar = ((jpa) jf9Var).f;
                tee.b(uqaVar.getContext(), uqaVar.k1.getCurrentAccount(), uqaVar.c1, this.b, this.c, this.d, this.e, this.f, uqaVar.u1);
                break;
        }
    }
}
