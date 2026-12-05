// default package

import android.content.Context;
import android.text.Editable;
import org.telegram.ui.UserInfoActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class qic extends dw3 {
    public final /* synthetic */ byte F;
    public final /* synthetic */ UserInfoActivity G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qic(UserInfoActivity userInfoActivity, Context context, String str, int i, hvb hvbVar) {
        super(context, str, true, false, i, hvbVar);
        this.F = (byte) 2;
        this.G = userInfoActivity;
    }

    @Override // dw3
    public final void b(Editable editable) {
        byte b = this.F;
        UserInfoActivity userInfoActivity = this.G;
        switch (b) {
            case 0:
                userInfoActivity.f0(true);
                break;
            case 1:
                userInfoActivity.f0(true);
                break;
            default:
                userInfoActivity.f0(true);
                userInfoActivity.j0();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qic(UserInfoActivity userInfoActivity, Context context, String str, hvb hvbVar, byte b) {
        super(context, str, false, false, -1, hvbVar);
        this.F = b;
        this.G = userInfoActivity;
    }
}
