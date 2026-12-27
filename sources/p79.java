// default package

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p79 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c89 b;

    public /* synthetic */ p79(c89 c89Var, byte b) {
        this.a = b;
        this.b = c89Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        c89 c89Var = this.b;
        switch (b) {
            case 0:
                ProfileActivity profileActivity = c89Var.e;
                RectF rectF = ProfileActivity.o7;
                profileActivity.w3();
                break;
            case 1:
                ProfileActivity profileActivity2 = c89Var.e;
                profileActivity2.getMessagesController().N3(profileActivity2, profileActivity2.getMessagesController().b2(Long.valueOf(profileActivity2.h1)), null, profileActivity2.getClassGuid(), null, false, false);
                break;
            default:
                ProfileActivity profileActivity3 = c89Var.e;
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
