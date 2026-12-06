// default package

import android.webkit.GeolocationPermissions;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class hw0 implements pv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nw0 b;
    public final /* synthetic */ GeolocationPermissions.Callback c;
    public final /* synthetic */ String d;

    public /* synthetic */ hw0(nw0 nw0Var, GeolocationPermissions.Callback callback, String str, byte b) {
        this.a = b;
        this.b = nw0Var;
        this.c = callback;
        this.d = str;
    }

    @Override // pv2
    public final void accept(Object obj) {
        byte b = this.a;
        byte b2 = 1;
        String str = this.d;
        GeolocationPermissions.Callback callback = this.c;
        nw0 nw0Var = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                if (nw0Var.a != null) {
                    nw0Var.a = null;
                    if (!bool.booleanValue()) {
                        callback.invoke(str, false, false);
                        break;
                    } else {
                        hw0 hw0Var = new hw0(nw0Var, callback, str, b2);
                        boolean z = uw0.R0;
                        nw0Var.e.R.R(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, hw0Var);
                        break;
                    }
                }
                break;
            default:
                callback.invoke(str, bool.booleanValue(), false);
                if (bool.booleanValue()) {
                    nw0Var.e.R.U = true;
                    break;
                }
                break;
        }
    }
}
