// default package

import android.content.Context;
import android.text.Editable;
import org.telegram.ui.UserInfoActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class bif extends qu3 {
    public final /* synthetic */ byte I;
    public final /* synthetic */ UserInfoActivity J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bif(UserInfoActivity userInfoActivity, Context context, String str, int i, ave aveVar) {
        super(context, str, true, false, i, aveVar);
        this.I = (byte) 2;
        this.J = userInfoActivity;
    }

    @Override // qu3
    public final void b(Editable editable) {
        byte b = this.I;
        UserInfoActivity userInfoActivity = this.J;
        switch (b) {
            case 0:
                userInfoActivity.l0(true);
                break;
            case 1:
                userInfoActivity.l0(true);
                break;
            default:
                userInfoActivity.l0(true);
                userInfoActivity.r0();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bif(UserInfoActivity userInfoActivity, Context context, String str, ave aveVar, byte b) {
        super(context, str, false, false, -1, aveVar);
        this.I = b;
        this.J = userInfoActivity;
    }
}
