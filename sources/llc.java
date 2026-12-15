// default package

import android.content.Context;
import android.text.Editable;
import org.telegram.ui.UserInfoActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class llc extends ax3 {
    public final /* synthetic */ byte F;
    public final /* synthetic */ UserInfoActivity G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public llc(UserInfoActivity userInfoActivity, Context context, String str, int i, cyb cybVar) {
        super(context, str, true, false, i, cybVar);
        this.F = (byte) 2;
        this.G = userInfoActivity;
    }

    @Override // ax3
    public final void b(Editable editable) {
        byte b = this.F;
        UserInfoActivity userInfoActivity = this.G;
        switch (b) {
            case 0:
                userInfoActivity.g0(true);
                break;
            case 1:
                userInfoActivity.g0(true);
                break;
            default:
                userInfoActivity.g0(true);
                userInfoActivity.k0();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ llc(UserInfoActivity userInfoActivity, Context context, String str, cyb cybVar, byte b) {
        super(context, str, false, false, -1, cybVar);
        this.F = b;
        this.G = userInfoActivity;
    }
}
