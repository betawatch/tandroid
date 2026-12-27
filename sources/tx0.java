// default package

import android.webkit.GeolocationPermissions;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class tx0 implements fy2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zx0 b;
    public final /* synthetic */ GeolocationPermissions.Callback c;
    public final /* synthetic */ String d;

    public /* synthetic */ tx0(zx0 zx0Var, GeolocationPermissions.Callback callback, String str, byte b) {
        this.a = b;
        this.b = zx0Var;
        this.c = callback;
        this.d = str;
    }

    @Override // fy2
    public final void accept(Object obj) {
        byte b = this.a;
        byte b2 = 1;
        String str = this.d;
        GeolocationPermissions.Callback callback = this.c;
        zx0 zx0Var = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                if (zx0Var.a != null) {
                    zx0Var.a = null;
                    if (!bool.booleanValue()) {
                        callback.invoke(str, false, false);
                        break;
                    } else {
                        tx0 tx0Var = new tx0(zx0Var, callback, str, b2);
                        boolean z = hy0.U0;
                        zx0Var.e.U.R(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, tx0Var);
                        break;
                    }
                }
                break;
            default:
                callback.invoke(str, bool.booleanValue(), false);
                if (bool.booleanValue()) {
                    zx0Var.e.U.a0 = true;
                    break;
                }
                break;
        }
    }
}
