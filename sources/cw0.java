// default package

import android.webkit.GeolocationPermissions;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cw0 implements mv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iw0 b;
    public final /* synthetic */ GeolocationPermissions.Callback c;
    public final /* synthetic */ String d;

    public /* synthetic */ cw0(iw0 iw0Var, GeolocationPermissions.Callback callback, String str, byte b) {
        this.a = b;
        this.b = iw0Var;
        this.c = callback;
        this.d = str;
    }

    @Override // mv2
    public final void accept(Object obj) {
        byte b = this.a;
        byte b2 = 1;
        String str = this.d;
        GeolocationPermissions.Callback callback = this.c;
        iw0 iw0Var = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                if (iw0Var.a != null) {
                    iw0Var.a = null;
                    if (!bool.booleanValue()) {
                        callback.invoke(str, false, false);
                        break;
                    } else {
                        cw0 cw0Var = new cw0(iw0Var, callback, str, b2);
                        boolean z = pw0.R0;
                        iw0Var.e.R.R(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, cw0Var);
                        break;
                    }
                }
                break;
            default:
                callback.invoke(str, bool.booleanValue(), false);
                if (bool.booleanValue()) {
                    iw0Var.e.R.U = true;
                    break;
                }
                break;
        }
    }
}
