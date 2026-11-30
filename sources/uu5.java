// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uu5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.User b;
    public final /* synthetic */ String c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ qa9 h;

    public /* synthetic */ uu5(qa9 qa9Var, TLRPC.User user, String str, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.h = qa9Var;
        this.b = user;
        this.c = str;
        this.d = z;
        this.e = z2;
        this.f = z3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i;
        trb trbVar;
        byte b = this.a;
        qa9 qa9Var = this.h;
        switch (b) {
            case 0:
                ev5 ev5Var = ((zu5) qa9Var).c;
                pnb.b(ev5Var.getContext(), ev5Var.a, -ev5Var.a2, this.b, this.c, this.d, this.e, this.f, ev5Var.J0);
                break;
            case 1:
                ProfileActivity profileActivity = ((lv8) qa9Var).e;
                Activity parentActivity = profileActivity.getParentActivity();
                i = ((e) profileActivity).currentAccount;
                long a = profileActivity.a();
                trbVar = ((e) profileActivity).resourceProvider;
                pnb.b(parentActivity, i, a, this.b, this.c, this.d, this.e, this.f, trbVar);
                break;
            default:
                yma ymaVar = ((lla) qa9Var).f;
                pnb.b(ymaVar.getContext(), ymaVar.y1.getCurrentAccount(), ymaVar.m1, this.b, this.c, this.d, this.e, this.f, ymaVar.I1);
                break;
        }
    }
}
