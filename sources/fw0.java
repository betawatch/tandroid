// default package

import android.webkit.PermissionRequest;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class fw0 implements pv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nw0 b;
    public final /* synthetic */ PermissionRequest c;
    public final /* synthetic */ String d;

    public /* synthetic */ fw0(nw0 nw0Var, PermissionRequest permissionRequest, String str, byte b) {
        this.a = b;
        this.b = nw0Var;
        this.c = permissionRequest;
        this.d = str;
    }

    @Override // pv2
    public final void accept(Object obj) {
        byte b = this.a;
        String str = this.d;
        PermissionRequest permissionRequest = this.c;
        nw0 nw0Var = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                if (nw0Var.a != null) {
                    nw0Var.a = null;
                    if (!bool.booleanValue()) {
                        permissionRequest.deny();
                        break;
                    } else {
                        fw0 fw0Var = new fw0(nw0Var, permissionRequest, str, (byte) 2);
                        boolean z = uw0.R0;
                        nw0Var.e.R.R(new String[]{"android.permission.RECORD_AUDIO"}, fw0Var);
                        break;
                    }
                }
                break;
            case 1:
                if (nw0Var.a != null) {
                    nw0Var.a = null;
                    if (!bool.booleanValue()) {
                        permissionRequest.deny();
                        break;
                    } else {
                        fw0 fw0Var2 = new fw0(nw0Var, permissionRequest, str, (byte) 3);
                        boolean z2 = uw0.R0;
                        nw0Var.e.R.R(new String[]{"android.permission.CAMERA"}, fw0Var2);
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
                    nw0Var.e.R.U = true;
                    break;
                }
            default:
                if (!bool.booleanValue()) {
                    permissionRequest.deny();
                    break;
                } else {
                    permissionRequest.grant(new String[]{str});
                    nw0Var.e.R.U = true;
                    break;
                }
        }
    }
}
