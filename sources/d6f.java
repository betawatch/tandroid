// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.UserInfoActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d6f implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ UserInfoActivity b;

    public /* synthetic */ d6f(UserInfoActivity userInfoActivity, byte b) {
        this.a = b;
        this.b = userInfoActivity;
    }

    @Override // d8f
    public final void a(Object obj) {
        byte b = this.a;
        UserInfoActivity userInfoActivity = this.b;
        switch (b) {
            case 0:
                userInfoActivity.N = (gqb) obj;
                xa xaVar = userInfoActivity.y;
                if (xaVar != null) {
                    xaVar.j3.O(true);
                }
                userInfoActivity.n0(true);
                break;
            default:
                tub tubVar = (tub) obj;
                if (userInfoActivity.O != tubVar) {
                    userInfoActivity.O = tubVar;
                    if (tubVar != null) {
                        du2.v(null, 2131751156, u41.b0(userInfoActivity), R.raw.contact_check, 36);
                    }
                    userInfoActivity.n0(true);
                    xa xaVar2 = userInfoActivity.y;
                    if (xaVar2 != null) {
                        xaVar2.j3.O(true);
                        break;
                    }
                }
                break;
        }
    }
}
