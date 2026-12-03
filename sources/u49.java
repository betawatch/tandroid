// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u49 implements md {
    public final /* synthetic */ b59 a;

    public /* synthetic */ u49(b59 b59Var) {
        this.a = b59Var;
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        b59 b59Var = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            b59Var.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }
}
