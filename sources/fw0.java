// default package

import android.webkit.GeolocationPermissions;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class fw0 implements dt2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lw0 b;
    public final /* synthetic */ GeolocationPermissions.Callback c;
    public final /* synthetic */ String d;

    public /* synthetic */ fw0(lw0 lw0Var, GeolocationPermissions.Callback callback, String str, byte b) {
        this.a = b;
        this.b = lw0Var;
        this.c = callback;
        this.d = str;
    }

    @Override // dt2
    public final void accept(Object obj) {
        byte b = this.a;
        byte b2 = 1;
        String str = this.d;
        GeolocationPermissions.Callback callback = this.c;
        lw0 lw0Var = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                if (lw0Var.a != null) {
                    lw0Var.a = null;
                    if (!bool.booleanValue()) {
                        callback.invoke(str, false, false);
                        break;
                    } else {
                        fw0 fw0Var = new fw0(lw0Var, callback, str, b2);
                        boolean z = sw0.U0;
                        lw0Var.e.U.R(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, fw0Var);
                        break;
                    }
                }
                break;
            default:
                callback.invoke(str, bool.booleanValue(), false);
                if (bool.booleanValue()) {
                    lw0Var.e.U.a0 = true;
                    break;
                }
                break;
        }
    }
}
