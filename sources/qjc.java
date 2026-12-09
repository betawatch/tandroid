// default package

import android.content.Context;
import android.text.Editable;
import org.telegram.ui.UserInfoActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class qjc extends lw3 {
    public final /* synthetic */ byte F;
    public final /* synthetic */ UserInfoActivity G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qjc(UserInfoActivity userInfoActivity, Context context, String str, int i, iwb iwbVar) {
        super(context, str, true, false, i, iwbVar);
        this.F = (byte) 2;
        this.G = userInfoActivity;
    }

    @Override // lw3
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
    public /* synthetic */ qjc(UserInfoActivity userInfoActivity, Context context, String str, iwb iwbVar, byte b) {
        super(context, str, false, false, -1, iwbVar);
        this.F = b;
        this.G = userInfoActivity;
    }
}
