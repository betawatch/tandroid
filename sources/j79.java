// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class j79 implements ud {
    public final /* synthetic */ r79 a;

    public /* synthetic */ j79(r79 r79Var) {
        this.a = r79Var;
    }

    @Override // ud
    public final void p(ce ceVar, int i) {
        r79 r79Var = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            r79Var.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }
}
