// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b49 implements ed {
    public final /* synthetic */ j49 a;

    public /* synthetic */ b49(j49 j49Var) {
        this.a = j49Var;
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        j49 j49Var = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            j49Var.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }
}
