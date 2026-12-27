// default package

import android.webkit.PermissionRequest;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rx0 implements gy2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zx0 b;
    public final /* synthetic */ PermissionRequest c;
    public final /* synthetic */ String d;

    public /* synthetic */ rx0(zx0 zx0Var, PermissionRequest permissionRequest, String str, byte b) {
        this.a = b;
        this.b = zx0Var;
        this.c = permissionRequest;
        this.d = str;
    }

    @Override // gy2
    public final void accept(Object obj) {
        byte b = this.a;
        String str = this.d;
        PermissionRequest permissionRequest = this.c;
        zx0 zx0Var = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                if (zx0Var.a != null) {
                    zx0Var.a = null;
                    if (!bool.booleanValue()) {
                        permissionRequest.deny();
                        break;
                    } else {
                        rx0 rx0Var = new rx0(zx0Var, permissionRequest, str, (byte) 2);
                        boolean z = hy0.U0;
                        zx0Var.e.U.R(new String[]{"android.permission.RECORD_AUDIO"}, rx0Var);
                        break;
                    }
                }
                break;
            case 1:
                if (zx0Var.a != null) {
                    zx0Var.a = null;
                    if (!bool.booleanValue()) {
                        permissionRequest.deny();
                        break;
                    } else {
                        rx0 rx0Var2 = new rx0(zx0Var, permissionRequest, str, (byte) 3);
                        boolean z2 = hy0.U0;
                        zx0Var.e.U.R(new String[]{"android.permission.CAMERA"}, rx0Var2);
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
                    zx0Var.e.U.a0 = true;
                    break;
                }
            default:
                if (!bool.booleanValue()) {
                    permissionRequest.deny();
                    break;
                } else {
                    permissionRequest.grant(new String[]{str});
                    zx0Var.e.U.a0 = true;
                    break;
                }
        }
    }
}
