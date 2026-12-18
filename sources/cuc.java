// default package

import android.content.Context;
import android.text.Editable;
import org.telegram.ui.UserInfoActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class cuc extends nz3 {
    public final /* synthetic */ byte I;
    public final /* synthetic */ UserInfoActivity J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cuc(UserInfoActivity userInfoActivity, Context context, String str, int i, f6c f6cVar) {
        super(context, str, true, false, i, f6cVar);
        this.I = (byte) 2;
        this.J = userInfoActivity;
    }

    @Override // nz3
    public final void b(Editable editable) {
        byte b = this.I;
        UserInfoActivity userInfoActivity = this.J;
        switch (b) {
            case 0:
                userInfoActivity.m0(true);
                break;
            case 1:
                userInfoActivity.m0(true);
                break;
            default:
                userInfoActivity.m0(true);
                userInfoActivity.q0();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cuc(UserInfoActivity userInfoActivity, Context context, String str, f6c f6cVar, byte b) {
        super(context, str, false, false, -1, f6cVar);
        this.I = b;
        this.J = userInfoActivity;
    }
}
