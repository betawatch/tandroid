// default package

import android.webkit.PermissionRequest;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class nv0 implements su2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vv0 b;
    public final /* synthetic */ PermissionRequest c;
    public final /* synthetic */ String d;

    public /* synthetic */ nv0(vv0 vv0Var, PermissionRequest permissionRequest, String str, byte b) {
        this.a = b;
        this.b = vv0Var;
        this.c = permissionRequest;
        this.d = str;
    }

    @Override // su2
    public final void accept(Object obj) {
        byte b = this.a;
        String str = this.d;
        PermissionRequest permissionRequest = this.c;
        vv0 vv0Var = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                if (vv0Var.a != null) {
                    vv0Var.a = null;
                    if (!bool.booleanValue()) {
                        permissionRequest.deny();
                        break;
                    } else {
                        nv0 nv0Var = new nv0(vv0Var, permissionRequest, str, (byte) 2);
                        boolean z = cw0.R0;
                        vv0Var.e.R.R(new String[]{"android.permission.RECORD_AUDIO"}, nv0Var);
                        break;
                    }
                }
                break;
            case 1:
                if (vv0Var.a != null) {
                    vv0Var.a = null;
                    if (!bool.booleanValue()) {
                        permissionRequest.deny();
                        break;
                    } else {
                        nv0 nv0Var2 = new nv0(vv0Var, permissionRequest, str, (byte) 3);
                        boolean z2 = cw0.R0;
                        vv0Var.e.R.R(new String[]{"android.permission.CAMERA"}, nv0Var2);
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
                    vv0Var.e.R.U = true;
                    break;
                }
            default:
                if (!bool.booleanValue()) {
                    permissionRequest.deny();
                    break;
                } else {
                    permissionRequest.grant(new String[]{str});
                    vv0Var.e.R.U = true;
                    break;
                }
        }
    }
}
