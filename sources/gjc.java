// default package

import android.content.Context;
import android.text.Editable;
import org.telegram.ui.UserInfoActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class gjc extends jw3 {
    public final /* synthetic */ byte F;
    public final /* synthetic */ UserInfoActivity G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gjc(UserInfoActivity userInfoActivity, Context context, String str, int i, ewb ewbVar) {
        super(context, str, true, false, i, ewbVar);
        this.F = (byte) 2;
        this.G = userInfoActivity;
    }

    @Override // jw3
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
    public /* synthetic */ gjc(UserInfoActivity userInfoActivity, Context context, String str, ewb ewbVar, byte b) {
        super(context, str, false, false, -1, ewbVar);
        this.F = b;
        this.G = userInfoActivity;
    }
}
