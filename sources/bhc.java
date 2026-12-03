// default package

import android.content.Context;
import android.text.Editable;
import org.telegram.ui.UserInfoActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class bhc extends cw3 {
    public final /* synthetic */ byte F;
    public final /* synthetic */ UserInfoActivity G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bhc(UserInfoActivity userInfoActivity, Context context, String str, int i, stb stbVar) {
        super(context, str, true, false, i, stbVar);
        this.F = (byte) 2;
        this.G = userInfoActivity;
    }

    @Override // cw3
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
    public /* synthetic */ bhc(UserInfoActivity userInfoActivity, Context context, String str, stb stbVar, byte b) {
        super(context, str, false, false, -1, stbVar);
        this.F = b;
        this.G = userInfoActivity;
    }
}
