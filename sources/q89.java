// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q89 implements vd {
    public final /* synthetic */ y89 a;

    public /* synthetic */ q89(y89 y89Var) {
        this.a = y89Var;
    }

    @Override // vd
    public final void o(de deVar, int i) {
        y89 y89Var = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            y89Var.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }
}
