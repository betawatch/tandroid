// default package

import android.webkit.PermissionRequest;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bv0 implements yt2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kv0 b;
    public final /* synthetic */ PermissionRequest c;
    public final /* synthetic */ String d;

    public /* synthetic */ bv0(kv0 kv0Var, PermissionRequest permissionRequest, String str, byte b) {
        this.a = b;
        this.b = kv0Var;
        this.c = permissionRequest;
        this.d = str;
    }

    @Override // yt2
    public final void accept(Object obj) {
        byte b = this.a;
        String str = this.d;
        PermissionRequest permissionRequest = this.c;
        kv0 kv0Var = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                if (kv0Var.a != null) {
                    kv0Var.a = null;
                    if (!bool.booleanValue()) {
                        permissionRequest.deny();
                        break;
                    } else {
                        bv0 bv0Var = new bv0(kv0Var, permissionRequest, str, (byte) 2);
                        boolean z = rv0.R0;
                        kv0Var.e.R.R(new String[]{"android.permission.RECORD_AUDIO"}, bv0Var);
                        break;
                    }
                }
                break;
            case 1:
                if (kv0Var.a != null) {
                    kv0Var.a = null;
                    if (!bool.booleanValue()) {
                        permissionRequest.deny();
                        break;
                    } else {
                        bv0 bv0Var2 = new bv0(kv0Var, permissionRequest, str, (byte) 3);
                        boolean z2 = rv0.R0;
                        kv0Var.e.R.R(new String[]{"android.permission.CAMERA"}, bv0Var2);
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
                    kv0Var.e.R.U = true;
                    break;
                }
            default:
                if (!bool.booleanValue()) {
                    permissionRequest.deny();
                    break;
                } else {
                    permissionRequest.grant(new String[]{str});
                    kv0Var.e.R.U = true;
                    break;
                }
        }
    }
}
