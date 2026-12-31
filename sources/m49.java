// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class m49 implements te {
    public final /* synthetic */ t49 a;

    public /* synthetic */ m49(t49 t49Var) {
        this.a = t49Var;
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        t49 t49Var = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            t49Var.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }
}
