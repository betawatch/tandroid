// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uc6 implements w7f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zc6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ uc6(zc6 zc6Var, String str, byte b) {
        this.a = b;
        this.b = zc6Var;
        this.c = str;
    }

    @Override // w7f
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = this.c;
        zc6 zc6Var = this.b;
        switch (b) {
            case 0:
                o3d o3dVar = (o3d) obj;
                zc6Var.c();
                if (o3dVar != null) {
                    zc6Var.v(new PasskeysActivity(o3dVar.passkeys), false);
                    if ("create".equalsIgnoreCase(str)) {
                        zc6Var.y("addPasskeyRow");
                        break;
                    }
                }
                break;
            default:
                oc5 oc5Var = (oc5) obj;
                String str2 = (String) obj2;
                zc6Var.c();
                if (oc5Var != null) {
                    e T = LaunchActivity.T();
                    if (T != null && T.getContext() != null) {
                        sc5.D(T.getContext(), zc6Var.b, oc5Var, null, T.getResourceProvider(), null, new tc6(zc6Var, str, (byte) 2));
                        break;
                    }
                } else {
                    if (str2 == null) {
                        str2 = ki6.M0(2131742351, null);
                    }
                    u41.c0(str2);
                    break;
                }
                break;
        }
    }
}
