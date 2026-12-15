// default package

import android.content.Context;
import android.text.Editable;
import org.telegram.ui.UserInfoActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class jlc extends ax3 {
    public final /* synthetic */ byte F;
    public final /* synthetic */ UserInfoActivity G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jlc(UserInfoActivity userInfoActivity, Context context, String str, int i, ayb aybVar) {
        super(context, str, true, false, i, aybVar);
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
    public /* synthetic */ jlc(UserInfoActivity userInfoActivity, Context context, String str, ayb aybVar, byte b) {
        super(context, str, false, false, -1, aybVar);
        this.F = b;
        this.G = userInfoActivity;
    }
}
