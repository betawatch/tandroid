// default package

import android.webkit.PermissionRequest;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final /* synthetic */ class aw0 implements mv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iw0 b;
    public final /* synthetic */ PermissionRequest c;
    public final /* synthetic */ String d;

    public /* synthetic */ aw0(iw0 iw0Var, PermissionRequest permissionRequest, String str, byte b) {
        this.a = b;
        this.b = iw0Var;
        this.c = permissionRequest;
        this.d = str;
    }

    @Override // mv2
    public final void accept(Object obj) {
        byte b = this.a;
        String str = this.d;
        PermissionRequest permissionRequest = this.c;
        iw0 iw0Var = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                if (iw0Var.a != null) {
                    iw0Var.a = null;
                    if (!bool.booleanValue()) {
                        permissionRequest.deny();
                        break;
                    } else {
                        aw0 aw0Var = new aw0(iw0Var, permissionRequest, str, (byte) 2);
                        boolean z = pw0.R0;
                        iw0Var.e.R.R(new String[]{"android.permission.RECORD_AUDIO"}, aw0Var);
                        break;
                    }
                }
                break;
            case 1:
                if (iw0Var.a != null) {
                    iw0Var.a = null;
                    if (!bool.booleanValue()) {
                        permissionRequest.deny();
                        break;
                    } else {
                        aw0 aw0Var2 = new aw0(iw0Var, permissionRequest, str, (byte) 3);
                        boolean z2 = pw0.R0;
                        iw0Var.e.R.R(new String[]{"android.permission.CAMERA"}, aw0Var2);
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
                    iw0Var.e.R.U = true;
                    break;
                }
            default:
                if (!bool.booleanValue()) {
                    permissionRequest.deny();
                    break;
                } else {
                    permissionRequest.grant(new String[]{str});
                    iw0Var.e.R.U = true;
                    break;
                }
        }
    }
}
