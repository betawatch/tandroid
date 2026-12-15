// default package

import android.content.Context;
import android.text.Editable;
import org.telegram.ui.UserInfoActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class glc extends zw3 {
    public final /* synthetic */ byte F;
    public final /* synthetic */ UserInfoActivity G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public glc(UserInfoActivity userInfoActivity, Context context, String str, int i, yxb yxbVar) {
        super(context, str, true, false, i, yxbVar);
        this.F = (byte) 2;
        this.G = userInfoActivity;
    }

    @Override // zw3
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
    public /* synthetic */ glc(UserInfoActivity userInfoActivity, Context context, String str, yxb yxbVar, byte b) {
        super(context, str, false, false, -1, yxbVar);
        this.F = b;
        this.G = userInfoActivity;
    }
}
