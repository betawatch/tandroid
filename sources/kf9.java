// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class kf9 implements wd {
    public final /* synthetic */ tf9 a;

    public /* synthetic */ kf9(tf9 tf9Var) {
        this.a = tf9Var;
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        tf9 tf9Var = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            tf9Var.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }
}
