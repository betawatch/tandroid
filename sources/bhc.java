// default package

import android.content.Context;
import android.text.Editable;
import org.telegram.ui.UserInfoActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class bhc extends bw3 {
    public final /* synthetic */ byte F;
    public final /* synthetic */ UserInfoActivity G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bhc(UserInfoActivity userInfoActivity, Context context, String str, int i, stb stbVar) {
        super(context, str, true, false, i, stbVar);
        this.F = (byte) 2;
        this.G = userInfoActivity;
    }

    @Override // bw3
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
