// default package

import android.view.View;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m09 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y09 b;

    public /* synthetic */ m09(y09 y09Var, byte b) {
        this.a = b;
        this.b = y09Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        y09 y09Var = this.b;
        switch (b) {
            case 0:
                ProfileActivity profileActivity = y09Var.f;
                profileActivity.getMessagesController().H3(profileActivity, profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1)), null, profileActivity.getClassGuid(), null, false, false);
                break;
            default:
                ProfileActivity profileActivity2 = y09Var.f;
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
