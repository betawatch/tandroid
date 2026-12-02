// default package

import android.content.Context;
import android.text.Editable;
import org.telegram.ui.UserInfoActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class ggc extends hv3 {
    public final /* synthetic */ byte F;
    public final /* synthetic */ UserInfoActivity G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ggc(UserInfoActivity userInfoActivity, Context context, String str, int i, atb atbVar) {
        super(context, str, true, false, i, atbVar);
        this.F = (byte) 2;
        this.G = userInfoActivity;
    }

    @Override // hv3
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
    public /* synthetic */ ggc(UserInfoActivity userInfoActivity, Context context, String str, atb atbVar, byte b) {
        super(context, str, false, false, -1, atbVar);
        this.F = b;
        this.G = userInfoActivity;
    }
}
