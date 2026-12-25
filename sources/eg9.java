// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class eg9 implements we {
    public final /* synthetic */ ng9 a;

    public /* synthetic */ eg9(ng9 ng9Var) {
        this.a = ng9Var;
    }

    @Override // we
    public final void y(ef efVar, int i) {
        ng9 ng9Var = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            ng9Var.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }
}
