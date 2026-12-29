// default package

import android.webkit.PermissionRequest;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class sw0 implements pv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ax0 b;
    public final /* synthetic */ PermissionRequest c;
    public final /* synthetic */ String d;

    public /* synthetic */ sw0(ax0 ax0Var, PermissionRequest permissionRequest, String str, byte b) {
        this.a = b;
        this.b = ax0Var;
        this.c = permissionRequest;
        this.d = str;
    }

    @Override // pv2
    public final void accept(Object obj) {
        byte b = this.a;
        String str = this.d;
        PermissionRequest permissionRequest = this.c;
        ax0 ax0Var = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                if (ax0Var.a != null) {
                    ax0Var.a = null;
                    if (!bool.booleanValue()) {
                        permissionRequest.deny();
                        break;
                    } else {
                        sw0 sw0Var = new sw0(ax0Var, permissionRequest, str, (byte) 2);
                        boolean z = hx0.U0;
                        ax0Var.e.U.R(new String[]{"android.permission.RECORD_AUDIO"}, sw0Var);
                        break;
                    }
                }
                break;
            case 1:
                if (ax0Var.a != null) {
                    ax0Var.a = null;
                    if (!bool.booleanValue()) {
                        permissionRequest.deny();
                        break;
                    } else {
                        sw0 sw0Var2 = new sw0(ax0Var, permissionRequest, str, (byte) 3);
                        boolean z2 = hx0.U0;
                        ax0Var.e.U.R(new String[]{"android.permission.CAMERA"}, sw0Var2);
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
                    ax0Var.e.U.a0 = true;
                    break;
                }
            default:
                if (!bool.booleanValue()) {
                    permissionRequest.deny();
                    break;
                } else {
                    permissionRequest.grant(new String[]{str});
                    ax0Var.e.U.a0 = true;
                    break;
                }
        }
    }
}
