// default package

import android.content.Context;
import android.text.Editable;
import org.telegram.ui.UserInfoActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class sdc extends ju3 {
    public final /* synthetic */ byte F;
    public final /* synthetic */ UserInfoActivity G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sdc(UserInfoActivity userInfoActivity, Context context, String str, int i, kqb kqbVar) {
        super(context, str, true, false, i, kqbVar);
        this.F = (byte) 2;
        this.G = userInfoActivity;
    }

    @Override // ju3
    public final void b(Editable editable) {
        byte b = this.F;
        UserInfoActivity userInfoActivity = this.G;
        switch (b) {
            case 0:
                userInfoActivity.d0(true);
                break;
            case 1:
                userInfoActivity.d0(true);
                break;
            default:
                userInfoActivity.d0(true);
                userInfoActivity.h0();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sdc(UserInfoActivity userInfoActivity, Context context, String str, kqb kqbVar, byte b) {
        super(context, str, false, false, -1, kqbVar);
        this.F = b;
        this.G = userInfoActivity;
    }
}
