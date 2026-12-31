// default package

import android.webkit.GeolocationPermissions;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class jw0 implements au2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pw0 b;
    public final /* synthetic */ GeolocationPermissions.Callback c;
    public final /* synthetic */ String d;

    public /* synthetic */ jw0(pw0 pw0Var, GeolocationPermissions.Callback callback, String str, byte b) {
        this.a = b;
        this.b = pw0Var;
        this.c = callback;
        this.d = str;
    }

    @Override // au2
    public final void accept(Object obj) {
        byte b = this.a;
        byte b2 = 1;
        String str = this.d;
        GeolocationPermissions.Callback callback = this.c;
        pw0 pw0Var = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                if (pw0Var.a != null) {
                    pw0Var.a = null;
                    if (!bool.booleanValue()) {
                        callback.invoke(str, false, false);
                        break;
                    } else {
                        jw0 jw0Var = new jw0(pw0Var, callback, str, b2);
                        boolean z = ww0.U0;
                        pw0Var.e.U.R(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, jw0Var);
                        break;
                    }
                }
                break;
            default:
                callback.invoke(str, bool.booleanValue(), false);
                if (bool.booleanValue()) {
                    pw0Var.e.U.a0 = true;
                    break;
                }
                break;
        }
    }
}
