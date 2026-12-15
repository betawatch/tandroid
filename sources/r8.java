// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r8 implements vd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x8 b;

    public /* synthetic */ r8(x8 x8Var, byte b) {
        this.a = b;
        this.b = x8Var;
    }

    @Override // vd
    public final void o(de deVar, int i) {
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
                    cg4.g(e, true);
                    return;
                }
            default:
                no6 no6Var = new no6();
                no6Var.G = (byte) 2;
                x8Var.presentFragment(no6Var, true);
                break;
        }
    }
}
