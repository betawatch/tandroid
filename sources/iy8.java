// default package

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iy8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ProfileActivity b;
    public final /* synthetic */ String c;

    public /* synthetic */ iy8(ProfileActivity profileActivity, String str, byte b) {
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
                RectF rectF = ProfileActivity.s7;
                v11.u(profileActivity.getParentActivity(), "https://" + profileActivity.getMessagesController().P2 + "/nft/" + str);
                break;
            default:
                RectF rectF2 = ProfileActivity.s7;
                v11.u(profileActivity.getParentActivity(), "https://" + profileActivity.getMessagesController().P2 + "/nft/" + str);
                break;
        }
    }
}
