// default package

import android.webkit.PermissionRequest;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class hw0 implements au2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pw0 b;
    public final /* synthetic */ PermissionRequest c;
    public final /* synthetic */ String d;

    public /* synthetic */ hw0(pw0 pw0Var, PermissionRequest permissionRequest, String str, byte b) {
        this.a = b;
        this.b = pw0Var;
        this.c = permissionRequest;
        this.d = str;
    }

    @Override // au2
    public final void accept(Object obj) {
        byte b = this.a;
        String str = this.d;
        PermissionRequest permissionRequest = this.c;
        pw0 pw0Var = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                if (pw0Var.a != null) {
                    pw0Var.a = null;
                    if (!bool.booleanValue()) {
                        permissionRequest.deny();
                        break;
                    } else {
                        hw0 hw0Var = new hw0(pw0Var, permissionRequest, str, (byte) 2);
                        boolean z = ww0.U0;
                        pw0Var.e.U.R(new String[]{"android.permission.RECORD_AUDIO"}, hw0Var);
                        break;
                    }
                }
                break;
            case 1:
                if (pw0Var.a != null) {
                    pw0Var.a = null;
                    if (!bool.booleanValue()) {
                        permissionRequest.deny();
                        break;
                    } else {
                        hw0 hw0Var2 = new hw0(pw0Var, permissionRequest, str, (byte) 3);
                        boolean z2 = ww0.U0;
                        pw0Var.e.U.R(new String[]{"android.permission.CAMERA"}, hw0Var2);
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
                    pw0Var.e.U.a0 = true;
                    break;
                }
            default:
                if (!bool.booleanValue()) {
                    permissionRequest.deny();
                    break;
                } else {
                    permissionRequest.grant(new String[]{str});
                    pw0Var.e.U.a0 = true;
                    break;
                }
        }
    }
}
