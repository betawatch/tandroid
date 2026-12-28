// default package

import android.webkit.PermissionRequest;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rw0 implements ov2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zw0 b;
    public final /* synthetic */ PermissionRequest c;
    public final /* synthetic */ String d;

    public /* synthetic */ rw0(zw0 zw0Var, PermissionRequest permissionRequest, String str, byte b) {
        this.a = b;
        this.b = zw0Var;
        this.c = permissionRequest;
        this.d = str;
    }

    @Override // ov2
    public final void accept(Object obj) {
        byte b = this.a;
        String str = this.d;
        PermissionRequest permissionRequest = this.c;
        zw0 zw0Var = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                if (zw0Var.a != null) {
                    zw0Var.a = null;
                    if (!bool.booleanValue()) {
                        permissionRequest.deny();
                        break;
                    } else {
                        rw0 rw0Var = new rw0(zw0Var, permissionRequest, str, (byte) 2);
                        boolean z = hx0.U0;
                        zw0Var.e.U.R(new String[]{"android.permission.RECORD_AUDIO"}, rw0Var);
                        break;
                    }
                }
                break;
            case 1:
                if (zw0Var.a != null) {
                    zw0Var.a = null;
                    if (!bool.booleanValue()) {
                        permissionRequest.deny();
                        break;
                    } else {
                        rw0 rw0Var2 = new rw0(zw0Var, permissionRequest, str, (byte) 3);
                        boolean z2 = hx0.U0;
                        zw0Var.e.U.R(new String[]{"android.permission.CAMERA"}, rw0Var2);
                        break;
                    }
                }
                break;
            case 2:
                if (!bool.booleanValue()) {
                    permissionRequest.deny();
                    break;
                } else {
                    permissionRequest.grant(new String[]{str});
                    zw0Var.e.U.a0 = true;
                    break;
                }
            default:
                if (!bool.booleanValue()) {
                    permissionRequest.deny();
                    break;
                } else {
                    permissionRequest.grant(new String[]{str});
                    zw0Var.e.U.a0 = true;
                    break;
                }
        }
    }
}
