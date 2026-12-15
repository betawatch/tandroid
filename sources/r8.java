// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
                lo6 lo6Var = new lo6();
                lo6Var.G = (byte) 2;
                x8Var.presentFragment(lo6Var, true);
                break;
        }
    }
}
