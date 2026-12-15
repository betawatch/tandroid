// default package

import android.webkit.GeolocationPermissions;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class lw0 implements fw2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rw0 b;
    public final /* synthetic */ GeolocationPermissions.Callback c;
    public final /* synthetic */ String d;

    public /* synthetic */ lw0(rw0 rw0Var, GeolocationPermissions.Callback callback, String str, byte b) {
        this.a = b;
        this.b = rw0Var;
        this.c = callback;
        this.d = str;
    }

    @Override // fw2
    public final void accept(Object obj) {
        byte b = this.a;
        byte b2 = 1;
        String str = this.d;
        GeolocationPermissions.Callback callback = this.c;
        rw0 rw0Var = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                if (rw0Var.a != null) {
                    rw0Var.a = null;
                    if (!bool.booleanValue()) {
                        callback.invoke(str, false, false);
                        break;
                    } else {
                        lw0 lw0Var = new lw0(rw0Var, callback, str, b2);
                        boolean z = zw0.R0;
                        rw0Var.e.R.R(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, lw0Var);
                        break;
                    }
                }
                break;
            default:
                callback.invoke(str, bool.booleanValue(), false);
                if (bool.booleanValue()) {
                    rw0Var.e.R.U = true;
                    break;
                }
                break;
        }
    }
}
