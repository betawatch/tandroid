// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.UserInfoActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class bif implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ UserInfoActivity b;

    public /* synthetic */ bif(UserInfoActivity userInfoActivity, byte b) {
        this.a = b;
        this.b = userInfoActivity;
    }

    @Override // yjf
    public final void a(Object obj) {
        byte b = this.a;
        UserInfoActivity userInfoActivity = this.b;
        switch (b) {
            case 0:
                userInfoActivity.N = (elb) obj;
                za zaVar = userInfoActivity.y;
                if (zaVar != null) {
                    zaVar.j3.O(true);
                }
                userInfoActivity.m0(true);
                break;
            default:
                iqb iqbVar = (iqb) obj;
                if (userInfoActivity.O != iqbVar) {
                    userInfoActivity.O = iqbVar;
                    if (iqbVar != null) {
                        os2.v(null, 2131751156, j41.b0(userInfoActivity), R.raw.contact_check, 36);
                    }
                    userInfoActivity.m0(true);
                    za zaVar2 = userInfoActivity.y;
                    if (zaVar2 != null) {
                        zaVar2.j3.O(true);
                        break;
                    }
                }
                break;
        }
    }
}
