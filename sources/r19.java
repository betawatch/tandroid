// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r19 implements ed {
    public final /* synthetic */ z19 a;

    public /* synthetic */ r19(z19 z19Var) {
        this.a = z19Var;
    }

    @Override // ed
    public final void w(hd hdVar, int i) {
        z19 z19Var = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            z19Var.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }
}
