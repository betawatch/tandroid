// default package

import android.content.Context;
import android.text.Editable;
import org.telegram.ui.UserInfoActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class cif extends zv3 {
    public final /* synthetic */ byte I;
    public final /* synthetic */ UserInfoActivity J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cif(UserInfoActivity userInfoActivity, Context context, String str, int i, wue wueVar) {
        super(context, str, true, false, i, wueVar);
        this.I = (byte) 2;
        this.J = userInfoActivity;
    }

    @Override // zv3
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
    public /* synthetic */ cif(UserInfoActivity userInfoActivity, Context context, String str, wue wueVar, byte b) {
        super(context, str, false, false, -1, wueVar);
        this.I = b;
        this.J = userInfoActivity;
    }
}
