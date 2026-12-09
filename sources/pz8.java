// default package

import android.view.View;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pz8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d09 b;

    public /* synthetic */ pz8(d09 d09Var, byte b) {
        this.a = b;
        this.b = d09Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        d09 d09Var = this.b;
        switch (b) {
            case 0:
                ProfileActivity profileActivity = d09Var.f;
                profileActivity.getMessagesController().H3(profileActivity, profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1)), null, profileActivity.getClassGuid(), null, false, false);
                break;
            default:
                ProfileActivity profileActivity2 = d09Var.f;
                profileActivity2.S4 = !profileActivity2.S4;
                if (!profileActivity2.R4) {
                    profileActivity2.R4 = true;
                }
                profileActivity2.t3();
                view.requestLayout();
                profileActivity2.d.g(profileActivity2.P3);
                int i = profileActivity2.J6;
                if (i >= 0) {
                    profileActivity2.c.g1(i, profileActivity2.K6 - profileActivity2.a.getPaddingTop());
                    break;
                }
                break;
        }
    }
}
