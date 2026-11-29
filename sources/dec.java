// default package

import android.content.Context;
import android.text.Editable;
import org.telegram.ui.UserInfoActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class dec extends iv3 {
    public final /* synthetic */ byte F;
    public final /* synthetic */ UserInfoActivity G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dec(UserInfoActivity userInfoActivity, Context context, String str, int i, wqb wqbVar) {
        super(context, str, true, false, i, wqbVar);
        this.F = (byte) 2;
        this.G = userInfoActivity;
    }

    @Override // iv3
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
    public /* synthetic */ dec(UserInfoActivity userInfoActivity, Context context, String str, wqb wqbVar, byte b) {
        super(context, str, false, false, -1, wqbVar);
        this.F = b;
        this.G = userInfoActivity;
    }
}
