// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class q8 implements ud {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w8 b;

    public /* synthetic */ q8(w8 w8Var, byte b) {
        this.a = b;
        this.b = w8Var;
    }

    @Override // ud
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        w8 w8Var = this.b;
        switch (b) {
            case 0:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    w8Var.getParentActivity().startActivity(intent);
                    break;
                } catch (Exception e) {
                    lf4.g(e, true);
                    return;
                }
            default:
                nn6 nn6Var = new nn6();
                nn6Var.G = (byte) 2;
                w8Var.presentFragment(nn6Var, true);
                break;
        }
    }
}
