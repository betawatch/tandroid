// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b29 implements rfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i29 b;

    public /* synthetic */ b29(i29 i29Var, byte b) {
        this.a = b;
        this.b = i29Var;
    }

    @Override // rfc
    public final void a(Object obj) {
        byte b = this.a;
        i29 i29Var = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                if (i29Var.getParentActivity() != null) {
                    m11.u(i29Var.getParentActivity(), str);
                    break;
                }
                break;
            default:
                w29 w29Var = i29Var.d;
                if (w29Var != null && !i29Var.isFinished) {
                    w29Var.d1(R.drawable.msg_download, nd6.M0(2131746166, null), null);
                    break;
                }
                break;
        }
    }
}
