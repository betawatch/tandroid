// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t79 implements vd {
    public final /* synthetic */ a89 a;

    public /* synthetic */ t79(a89 a89Var) {
        this.a = a89Var;
    }

    @Override // vd
    public final void m(de deVar, int i) {
        a89 a89Var = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            a89Var.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }
}
