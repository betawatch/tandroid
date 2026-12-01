// default package

import android.view.View;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dw8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pw8 b;

    public /* synthetic */ dw8(pw8 pw8Var, byte b) {
        this.a = b;
        this.b = pw8Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        pw8 pw8Var = this.b;
        switch (b) {
            case 0:
                ProfileActivity profileActivity = pw8Var.e;
                profileActivity.getMessagesController().G3(profileActivity, profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1)), null, profileActivity.getClassGuid(), null, false, false);
                break;
            default:
                ProfileActivity profileActivity2 = pw8Var.e;
                profileActivity2.S4 = !profileActivity2.S4;
                if (!profileActivity2.R4) {
                    profileActivity2.R4 = true;
                }
                profileActivity2.j3();
                view.requestLayout();
                profileActivity2.d.g(profileActivity2.P3);
                int i = profileActivity2.r6;
                if (i >= 0) {
                    profileActivity2.c.g1(i, profileActivity2.s6 - profileActivity2.a.getPaddingTop());
                    break;
                }
                break;
        }
    }
}
