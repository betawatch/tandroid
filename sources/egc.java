// default package

import android.content.Context;
import android.text.Editable;
import org.telegram.ui.UserInfoActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class egc extends iv3 {
    public final /* synthetic */ byte F;
    public final /* synthetic */ UserInfoActivity G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public egc(UserInfoActivity userInfoActivity, Context context, String str, int i, ysb ysbVar) {
        super(context, str, true, false, i, ysbVar);
        this.F = (byte) 2;
        this.G = userInfoActivity;
    }

    @Override // iv3
    public final void b(Editable editable) {
        byte b = this.F;
        UserInfoActivity userInfoActivity = this.G;
        switch (b) {
            case 0:
                userInfoActivity.e0(true);
                break;
            case 1:
                userInfoActivity.e0(true);
                break;
            default:
                userInfoActivity.e0(true);
                userInfoActivity.i0();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ egc(UserInfoActivity userInfoActivity, Context context, String str, ysb ysbVar, byte b) {
        super(context, str, false, false, -1, ysbVar);
        this.F = b;
        this.G = userInfoActivity;
    }
}
