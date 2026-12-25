// default package

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class u79 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h89 b;

    public /* synthetic */ u79(h89 h89Var, byte b) {
        this.a = b;
        this.b = h89Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        h89 h89Var = this.b;
        switch (b) {
            case 0:
                ProfileActivity profileActivity = h89Var.e;
                RectF rectF = ProfileActivity.o7;
                profileActivity.w3();
                break;
            case 1:
                ProfileActivity profileActivity2 = h89Var.e;
                profileActivity2.getMessagesController().M3(profileActivity2, profileActivity2.getMessagesController().b2(Long.valueOf(profileActivity2.h1)), null, profileActivity2.getClassGuid(), null, false, false);
                break;
            default:
                ProfileActivity profileActivity3 = h89Var.e;
                profileActivity3.a5 = !profileActivity3.a5;
                if (!profileActivity3.Z4) {
                    profileActivity3.Z4 = true;
                }
                profileActivity3.G3();
                view.requestLayout();
                profileActivity3.d.g(profileActivity3.S3);
                int i = profileActivity3.F6;
                if (i >= 0) {
                    profileActivity3.c.g1(i, profileActivity3.G6 - profileActivity3.a.getPaddingTop());
                    break;
                }
                break;
        }
    }
}
