// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e69 implements nd {
    public final /* synthetic */ l69 a;

    public /* synthetic */ e69(l69 l69Var) {
        this.a = l69Var;
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        l69 l69Var = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            l69Var.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }
}
