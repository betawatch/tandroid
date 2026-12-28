// default package

import android.webkit.GeolocationPermissions;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class tw0 implements ov2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zw0 b;
    public final /* synthetic */ GeolocationPermissions.Callback c;
    public final /* synthetic */ String d;

    public /* synthetic */ tw0(zw0 zw0Var, GeolocationPermissions.Callback callback, String str, byte b) {
        this.a = b;
        this.b = zw0Var;
        this.c = callback;
        this.d = str;
    }

    @Override // ov2
    public final void accept(Object obj) {
        byte b = this.a;
        byte b2 = 1;
        String str = this.d;
        GeolocationPermissions.Callback callback = this.c;
        zw0 zw0Var = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                if (zw0Var.a != null) {
                    zw0Var.a = null;
                    if (!bool.booleanValue()) {
                        callback.invoke(str, false, false);
                        break;
                    } else {
                        tw0 tw0Var = new tw0(zw0Var, callback, str, b2);
                        boolean z = hx0.U0;
                        zw0Var.e.U.R(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, tw0Var);
                        break;
                    }
                }
                break;
            default:
                callback.invoke(str, bool.booleanValue(), false);
                if (bool.booleanValue()) {
                    zw0Var.e.U.a0 = true;
                    break;
                }
                break;
        }
    }
}
