// default package

import android.webkit.GeolocationPermissions;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class mw0 implements vv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sw0 b;
    public final /* synthetic */ GeolocationPermissions.Callback c;
    public final /* synthetic */ String d;

    public /* synthetic */ mw0(sw0 sw0Var, GeolocationPermissions.Callback callback, String str, byte b) {
        this.a = b;
        this.b = sw0Var;
        this.c = callback;
        this.d = str;
    }

    @Override // vv2
    public final void accept(Object obj) {
        byte b = this.a;
        byte b2 = 1;
        String str = this.d;
        GeolocationPermissions.Callback callback = this.c;
        sw0 sw0Var = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                if (sw0Var.a != null) {
                    sw0Var.a = null;
                    if (!bool.booleanValue()) {
                        callback.invoke(str, false, false);
                        break;
                    } else {
                        mw0 mw0Var = new mw0(sw0Var, callback, str, b2);
                        boolean z = zw0.R0;
                        sw0Var.e.R.R(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, mw0Var);
                        break;
                    }
                }
                break;
            default:
                callback.invoke(str, bool.booleanValue(), false);
                if (bool.booleanValue()) {
                    sw0Var.e.R.U = true;
                    break;
                }
                break;
        }
    }
}
