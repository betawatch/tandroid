// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n89 implements vd {
    public final /* synthetic */ v89 a;

    public /* synthetic */ n89(v89 v89Var) {
        this.a = v89Var;
    }

    @Override // vd
    public final void o(de deVar, int i) {
        v89 v89Var = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            v89Var.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }
}
