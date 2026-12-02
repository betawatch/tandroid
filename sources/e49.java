// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
