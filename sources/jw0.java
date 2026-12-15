// default package

import android.webkit.PermissionRequest;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jw0 implements fw2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rw0 b;
    public final /* synthetic */ PermissionRequest c;
    public final /* synthetic */ String d;

    public /* synthetic */ jw0(rw0 rw0Var, PermissionRequest permissionRequest, String str, byte b) {
        this.a = b;
        this.b = rw0Var;
        this.c = permissionRequest;
        this.d = str;
    }

    @Override // fw2
    public final void accept(Object obj) {
        byte b = this.a;
        String str = this.d;
        PermissionRequest permissionRequest = this.c;
        rw0 rw0Var = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                if (rw0Var.a != null) {
                    rw0Var.a = null;
                    if (!bool.booleanValue()) {
                        permissionRequest.deny();
                        break;
                    } else {
                        jw0 jw0Var = new jw0(rw0Var, permissionRequest, str, (byte) 2);
                        boolean z = zw0.R0;
                        rw0Var.e.R.R(new String[]{"android.permission.RECORD_AUDIO"}, jw0Var);
                        break;
                    }
                }
                break;
            case 1:
                if (rw0Var.a != null) {
                    rw0Var.a = null;
                    if (!bool.booleanValue()) {
                        permissionRequest.deny();
                        break;
                    } else {
                        jw0 jw0Var2 = new jw0(rw0Var, permissionRequest, str, (byte) 3);
                        boolean z2 = zw0.R0;
                        rw0Var.e.R.R(new String[]{"android.permission.CAMERA"}, jw0Var2);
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
                    rw0Var.e.R.U = true;
                    break;
                }
            default:
                if (!bool.booleanValue()) {
                    permissionRequest.deny();
                    break;
                } else {
                    permissionRequest.grant(new String[]{str});
                    rw0Var.e.R.U = true;
                    break;
                }
        }
    }
}
