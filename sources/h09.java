// default package

import android.view.View;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h09 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v09 b;

    public /* synthetic */ h09(v09 v09Var, byte b) {
        this.a = b;
        this.b = v09Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        v09 v09Var = this.b;
        switch (b) {
            case 0:
                ProfileActivity profileActivity = v09Var.f;
                profileActivity.getMessagesController().H3(profileActivity, profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1)), null, profileActivity.getClassGuid(), null, false, false);
                break;
            default:
                ProfileActivity profileActivity2 = v09Var.f;
                profileActivity2.S4 = !profileActivity2.S4;
                if (!profileActivity2.R4) {
                    profileActivity2.R4 = true;
                }
                profileActivity2.u3();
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
