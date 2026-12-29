// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class u99 implements re {
    public final /* synthetic */ ba9 a;

    public /* synthetic */ u99(ba9 ba9Var) {
        this.a = ba9Var;
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        ba9 ba9Var = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            ba9Var.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }
}
