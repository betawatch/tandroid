// default package

import android.content.Context;
import android.text.Editable;
import org.telegram.ui.UserInfoActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class bvc extends t04 {
    public final /* synthetic */ byte I;
    public final /* synthetic */ UserInfoActivity J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bvc(UserInfoActivity userInfoActivity, Context context, String str, int i, z6c z6cVar) {
        super(context, str, true, false, i, z6cVar);
        this.I = (byte) 2;
        this.J = userInfoActivity;
    }

    @Override // t04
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
    public /* synthetic */ bvc(UserInfoActivity userInfoActivity, Context context, String str, z6c z6cVar, byte b) {
        super(context, str, false, false, -1, z6cVar);
        this.I = b;
        this.J = userInfoActivity;
    }
}
