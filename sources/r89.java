// default package

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r89 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e99 b;

    public /* synthetic */ r89(e99 e99Var, byte b) {
        this.a = b;
        this.b = e99Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        e99 e99Var = this.b;
        switch (b) {
            case 0:
                ProfileActivity profileActivity = e99Var.e;
                RectF rectF = ProfileActivity.o7;
                profileActivity.w3();
                break;
            case 1:
                ProfileActivity profileActivity2 = e99Var.e;
                profileActivity2.getMessagesController().L3(profileActivity2, profileActivity2.getMessagesController().a2(Long.valueOf(profileActivity2.h1)), null, profileActivity2.getClassGuid(), null, false, false);
                break;
            default:
                ProfileActivity profileActivity3 = e99Var.e;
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
