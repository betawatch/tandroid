// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r8 implements wd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x8 b;

    public /* synthetic */ r8(x8 x8Var, byte b) {
        this.a = b;
        this.b = x8Var;
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        x8 x8Var = this.b;
        switch (b) {
            case 0:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    x8Var.getParentActivity().startActivity(intent);
                    break;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            default:
                ut6 ut6Var = new ut6();
                ut6Var.J = (byte) 2;
                x8Var.presentFragment(ut6Var, true);
                break;
        }
    }
}
