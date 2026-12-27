// default package

import android.content.Context;
import android.text.Editable;
import org.telegram.ui.UserInfoActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class dee extends p04 {
    public final /* synthetic */ byte I;
    public final /* synthetic */ UserInfoActivity J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dee(UserInfoActivity userInfoActivity, Context context, String str, int i, bqd bqdVar) {
        super(context, str, true, false, i, bqdVar);
        this.I = (byte) 2;
        this.J = userInfoActivity;
    }

    @Override // p04
    public final void b(Editable editable) {
        byte b = this.I;
        UserInfoActivity userInfoActivity = this.J;
        switch (b) {
            case 0:
                userInfoActivity.n0(true);
                break;
            case 1:
                userInfoActivity.n0(true);
                break;
            default:
                userInfoActivity.n0(true);
                userInfoActivity.r0();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dee(UserInfoActivity userInfoActivity, Context context, String str, bqd bqdVar, byte b) {
        super(context, str, false, false, -1, bqdVar);
        this.I = b;
        this.J = userInfoActivity;
    }
}
