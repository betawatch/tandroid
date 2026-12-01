// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e49 implements ed {
    public final /* synthetic */ l49 a;

    public /* synthetic */ e49(l49 l49Var) {
        this.a = l49Var;
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        l49 l49Var = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            l49Var.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }
}
