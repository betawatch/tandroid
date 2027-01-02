// default package

import android.webkit.PermissionRequest;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class dw0 implements dt2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lw0 b;
    public final /* synthetic */ PermissionRequest c;
    public final /* synthetic */ String d;

    public /* synthetic */ dw0(lw0 lw0Var, PermissionRequest permissionRequest, String str, byte b) {
        this.a = b;
        this.b = lw0Var;
        this.c = permissionRequest;
        this.d = str;
    }

    @Override // dt2
    public final void accept(Object obj) {
        byte b = this.a;
        String str = this.d;
        PermissionRequest permissionRequest = this.c;
        lw0 lw0Var = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                if (lw0Var.a != null) {
                    lw0Var.a = null;
                    if (!bool.booleanValue()) {
                        permissionRequest.deny();
                        break;
                    } else {
                        dw0 dw0Var = new dw0(lw0Var, permissionRequest, str, (byte) 2);
                        boolean z = sw0.U0;
                        lw0Var.e.U.R(new String[]{"android.permission.RECORD_AUDIO"}, dw0Var);
                        break;
                    }
                }
                break;
            case 1:
                if (lw0Var.a != null) {
                    lw0Var.a = null;
                    if (!bool.booleanValue()) {
                        permissionRequest.deny();
                        break;
                    } else {
                        dw0 dw0Var2 = new dw0(lw0Var, permissionRequest, str, (byte) 3);
                        boolean z2 = sw0.U0;
                        lw0Var.e.U.R(new String[]{"android.permission.CAMERA"}, dw0Var2);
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
                    lw0Var.e.U.a0 = true;
                    break;
                }
            default:
                if (!bool.booleanValue()) {
                    permissionRequest.deny();
                    break;
                } else {
                    permissionRequest.grant(new String[]{str});
                    lw0Var.e.U.a0 = true;
                    break;
                }
        }
    }
}
