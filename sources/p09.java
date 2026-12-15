// default package

import android.view.View;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p09 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b19 b;

    public /* synthetic */ p09(b19 b19Var, byte b) {
        this.a = b;
        this.b = b19Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        b19 b19Var = this.b;
        switch (b) {
            case 0:
                ProfileActivity profileActivity = b19Var.f;
                profileActivity.getMessagesController().H3(profileActivity, profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1)), null, profileActivity.getClassGuid(), null, false, false);
                break;
            default:
                ProfileActivity profileActivity2 = b19Var.f;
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
