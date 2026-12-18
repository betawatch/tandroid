// default package

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i59 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ProfileActivity b;
    public final /* synthetic */ String c;

    public /* synthetic */ i59(ProfileActivity profileActivity, String str, byte b) {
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
                RectF rectF = ProfileActivity.v7;
                l21.u(profileActivity.getParentActivity(), "https://" + profileActivity.getMessagesController().S2 + "/nft/" + str);
                break;
            default:
                RectF rectF2 = ProfileActivity.v7;
                l21.u(profileActivity.getParentActivity(), "https://" + profileActivity.getMessagesController().S2 + "/nft/" + str);
                break;
        }
    }
}
