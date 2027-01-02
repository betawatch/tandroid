// default package

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class et8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qt8 b;

    public /* synthetic */ et8(qt8 qt8Var, byte b) {
        this.a = b;
        this.b = qt8Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        qt8 qt8Var = this.b;
        switch (b) {
            case 0:
                ProfileActivity profileActivity = qt8Var.e;
                RectF rectF = ProfileActivity.o7;
                profileActivity.w3();
                break;
            case 1:
                ProfileActivity profileActivity2 = qt8Var.e;
                profileActivity2.getMessagesController().L3(profileActivity2, profileActivity2.getMessagesController().b2(Long.valueOf(profileActivity2.h1)), null, profileActivity2.getClassGuid(), null, false, false);
                break;
            default:
                ProfileActivity profileActivity3 = qt8Var.e;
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
