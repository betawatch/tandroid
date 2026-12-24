// default package

import android.content.Context;
import android.text.Editable;
import org.telegram.ui.UserInfoActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class kwc extends v04 {
    public final /* synthetic */ byte I;
    public final /* synthetic */ UserInfoActivity J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kwc(UserInfoActivity userInfoActivity, Context context, String str, int i, h8c h8cVar) {
        super(context, str, true, false, i, h8cVar);
        this.I = (byte) 2;
        this.J = userInfoActivity;
    }

    @Override // v04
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
    public /* synthetic */ kwc(UserInfoActivity userInfoActivity, Context context, String str, h8c h8cVar, byte b) {
        super(context, str, false, false, -1, h8cVar);
        this.I = b;
        this.J = userInfoActivity;
    }
}
