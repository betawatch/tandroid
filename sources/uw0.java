// default package

import android.webkit.GeolocationPermissions;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class uw0 implements pv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ax0 b;
    public final /* synthetic */ GeolocationPermissions.Callback c;
    public final /* synthetic */ String d;

    public /* synthetic */ uw0(ax0 ax0Var, GeolocationPermissions.Callback callback, String str, byte b) {
        this.a = b;
        this.b = ax0Var;
        this.c = callback;
        this.d = str;
    }

    @Override // pv2
    public final void accept(Object obj) {
        byte b = this.a;
        byte b2 = 1;
        String str = this.d;
        GeolocationPermissions.Callback callback = this.c;
        ax0 ax0Var = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                if (ax0Var.a != null) {
                    ax0Var.a = null;
                    if (!bool.booleanValue()) {
                        callback.invoke(str, false, false);
                        break;
                    } else {
                        uw0 uw0Var = new uw0(ax0Var, callback, str, b2);
                        boolean z = hx0.U0;
                        ax0Var.e.U.R(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, uw0Var);
                        break;
                    }
                }
                break;
            default:
                callback.invoke(str, bool.booleanValue(), false);
                if (bool.booleanValue()) {
                    ax0Var.e.U.a0 = true;
                    break;
                }
                break;
        }
    }
}
