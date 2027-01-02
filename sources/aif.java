// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.UserInfoActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class aif implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ UserInfoActivity b;

    public /* synthetic */ aif(UserInfoActivity userInfoActivity, byte b) {
        this.a = b;
        this.b = userInfoActivity;
    }

    @Override // xjf
    public final void a(Object obj) {
        byte b = this.a;
        UserInfoActivity userInfoActivity = this.b;
        switch (b) {
            case 0:
                userInfoActivity.N = (wfb) obj;
                za zaVar = userInfoActivity.y;
                if (zaVar != null) {
                    zaVar.j3.O(true);
                }
                userInfoActivity.l0(true);
                break;
            default:
                jlb jlbVar = (jlb) obj;
                if (userInfoActivity.O != jlbVar) {
                    userInfoActivity.O = jlbVar;
                    if (jlbVar != null) {
                        sr2.u(null, 2131751156, d41.b0(userInfoActivity), R.raw.contact_check, 36);
                    }
                    userInfoActivity.l0(true);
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
