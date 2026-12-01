// default package

import android.webkit.GeolocationPermissions;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pv0 implements su2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vv0 b;
    public final /* synthetic */ GeolocationPermissions.Callback c;
    public final /* synthetic */ String d;

    public /* synthetic */ pv0(vv0 vv0Var, GeolocationPermissions.Callback callback, String str, byte b) {
        this.a = b;
        this.b = vv0Var;
        this.c = callback;
        this.d = str;
    }

    @Override // su2
    public final void accept(Object obj) {
        byte b = this.a;
        byte b2 = 1;
        String str = this.d;
        GeolocationPermissions.Callback callback = this.c;
        vv0 vv0Var = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                if (vv0Var.a != null) {
                    vv0Var.a = null;
                    if (!bool.booleanValue()) {
                        callback.invoke(str, false, false);
                        break;
                    } else {
                        pv0 pv0Var = new pv0(vv0Var, callback, str, b2);
                        boolean z = cw0.R0;
                        vv0Var.e.R.R(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, pv0Var);
                        break;
                    }
                }
                break;
            default:
                callback.invoke(str, bool.booleanValue(), false);
                if (bool.booleanValue()) {
                    vv0Var.e.R.U = true;
                    break;
                }
                break;
        }
    }
}
