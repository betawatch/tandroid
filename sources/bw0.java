// default package

import android.webkit.GeolocationPermissions;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final /* synthetic */ class bw0 implements lv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hw0 b;
    public final /* synthetic */ GeolocationPermissions.Callback c;
    public final /* synthetic */ String d;

    public /* synthetic */ bw0(hw0 hw0Var, GeolocationPermissions.Callback callback, String str, byte b) {
        this.a = b;
        this.b = hw0Var;
        this.c = callback;
        this.d = str;
    }

    @Override // lv2
    public final void accept(Object obj) {
        byte b = this.a;
        byte b2 = 1;
        String str = this.d;
        GeolocationPermissions.Callback callback = this.c;
        hw0 hw0Var = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                if (hw0Var.a != null) {
                    hw0Var.a = null;
                    if (!bool.booleanValue()) {
                        callback.invoke(str, false, false);
                        break;
                    } else {
                        bw0 bw0Var = new bw0(hw0Var, callback, str, b2);
                        boolean z = ow0.R0;
                        hw0Var.e.R.R(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, bw0Var);
                        break;
                    }
                }
                break;
            default:
                callback.invoke(str, bool.booleanValue(), false);
                if (bool.booleanValue()) {
                    hw0Var.e.R.U = true;
                    break;
                }
                break;
        }
    }
}
