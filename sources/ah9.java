// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ah9 implements ve {
    public final /* synthetic */ hh9 a;

    public /* synthetic */ ah9(hh9 hh9Var) {
        this.a = hh9Var;
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        hh9 hh9Var = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            hh9Var.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }
}
