// default package

import android.content.Context;
import android.text.Editable;
import org.telegram.ui.UserInfoActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class coc extends bx3 {
    public final /* synthetic */ byte F;
    public final /* synthetic */ UserInfoActivity G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public coc(UserInfoActivity userInfoActivity, Context context, String str, int i, k0c k0cVar) {
        super(context, str, true, false, i, k0cVar);
        this.F = (byte) 2;
        this.G = userInfoActivity;
    }

    @Override // bx3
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
    public /* synthetic */ coc(UserInfoActivity userInfoActivity, Context context, String str, k0c k0cVar, byte b) {
        super(context, str, false, false, -1, k0cVar);
        this.F = b;
        this.G = userInfoActivity;
    }
}
