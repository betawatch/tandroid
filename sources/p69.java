// default package

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p69 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ProfileActivity b;
    public final /* synthetic */ String c;

    public /* synthetic */ p69(ProfileActivity profileActivity, String str, byte b) {
        this.a = b;
        this.b = profileActivity;
        this.c = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        String str = this.c;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 0:
                RectF rectF = ProfileActivity.o7;
                g31.u(profileActivity.getParentActivity(), "https://" + profileActivity.getMessagesController().S2 + "/nft/" + str);
                break;
            default:
                RectF rectF2 = ProfileActivity.o7;
                g31.u(profileActivity.getParentActivity(), "https://" + profileActivity.getMessagesController().S2 + "/nft/" + str);
                break;
        }
    }
}
