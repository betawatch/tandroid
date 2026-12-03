// default package

import android.content.Context;
import android.text.Editable;
import org.telegram.ui.UserInfoActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ahc extends bw3 {
    public final /* synthetic */ byte F;
    public final /* synthetic */ UserInfoActivity G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ahc(UserInfoActivity userInfoActivity, Context context, String str, int i, rtb rtbVar) {
        super(context, str, true, false, i, rtbVar);
        this.F = (byte) 2;
        this.G = userInfoActivity;
    }

    @Override // bw3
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
    public /* synthetic */ ahc(UserInfoActivity userInfoActivity, Context context, String str, rtb rtbVar, byte b) {
        super(context, str, false, false, -1, rtbVar);
        this.F = b;
        this.G = userInfoActivity;
    }
}
