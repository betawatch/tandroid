// default package

import android.content.Context;
import android.text.Editable;
import org.telegram.ui.UserInfoActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class e6f extends px3 {
    public final /* synthetic */ byte I;
    public final /* synthetic */ UserInfoActivity J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e6f(UserInfoActivity userInfoActivity, Context context, String str, int i, wie wieVar) {
        super(context, str, true, false, i, wieVar);
        this.I = (byte) 2;
        this.J = userInfoActivity;
    }

    @Override // px3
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
    public /* synthetic */ e6f(UserInfoActivity userInfoActivity, Context context, String str, wie wieVar, byte b) {
        super(context, str, false, false, -1, wieVar);
        this.I = b;
        this.J = userInfoActivity;
    }
}
