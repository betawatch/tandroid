// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o89 implements vd {
    public final /* synthetic */ w89 a;

    public /* synthetic */ o89(w89 w89Var) {
        this.a = w89Var;
    }

    @Override // vd
    public final void o(de deVar, int i) {
        w89 w89Var = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            w89Var.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }
}
