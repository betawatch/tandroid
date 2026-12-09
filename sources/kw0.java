// default package

import android.webkit.PermissionRequest;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class kw0 implements vv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sw0 b;
    public final /* synthetic */ PermissionRequest c;
    public final /* synthetic */ String d;

    public /* synthetic */ kw0(sw0 sw0Var, PermissionRequest permissionRequest, String str, byte b) {
        this.a = b;
        this.b = sw0Var;
        this.c = permissionRequest;
        this.d = str;
    }

    @Override // vv2
    public final void accept(Object obj) {
        byte b = this.a;
        String str = this.d;
        PermissionRequest permissionRequest = this.c;
        sw0 sw0Var = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                if (sw0Var.a != null) {
                    sw0Var.a = null;
                    if (!bool.booleanValue()) {
                        permissionRequest.deny();
                        break;
                    } else {
                        kw0 kw0Var = new kw0(sw0Var, permissionRequest, str, (byte) 2);
                        boolean z = zw0.R0;
                        sw0Var.e.R.R(new String[]{"android.permission.RECORD_AUDIO"}, kw0Var);
                        break;
                    }
                }
                break;
            case 1:
                if (sw0Var.a != null) {
                    sw0Var.a = null;
                    if (!bool.booleanValue()) {
                        permissionRequest.deny();
                        break;
                    } else {
                        kw0 kw0Var2 = new kw0(sw0Var, permissionRequest, str, (byte) 3);
                        boolean z2 = zw0.R0;
                        sw0Var.e.R.R(new String[]{"android.permission.CAMERA"}, kw0Var2);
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
                    sw0Var.e.R.U = true;
                    break;
                }
            default:
                if (!bool.booleanValue()) {
                    permissionRequest.deny();
                    break;
                } else {
                    permissionRequest.grant(new String[]{str});
                    sw0Var.e.R.U = true;
                    break;
                }
        }
    }
}
