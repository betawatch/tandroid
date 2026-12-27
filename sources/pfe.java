// default package

import android.content.Context;
import android.text.Editable;
import org.telegram.ui.UserInfoActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class pfe extends q04 {
    public final /* synthetic */ byte I;
    public final /* synthetic */ UserInfoActivity J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pfe(UserInfoActivity userInfoActivity, Context context, String str, int i, krd krdVar) {
        super(context, str, true, false, i, krdVar);
        this.I = (byte) 2;
        this.J = userInfoActivity;
    }

    @Override // q04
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
    public /* synthetic */ pfe(UserInfoActivity userInfoActivity, Context context, String str, krd krdVar, byte b) {
        super(context, str, false, false, -1, krdVar);
        this.I = b;
        this.J = userInfoActivity;
    }
}
