// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class r8 implements we {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x8 b;

    public /* synthetic */ r8(x8 x8Var, byte b) {
        this.a = b;
        this.b = x8Var;
    }

    @Override // we
    public final void y(ef efVar, int i) {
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
                    rk4.g(e, true);
                    return;
                }
            default:
                bv6 bv6Var = new bv6();
                bv6Var.J = (byte) 2;
                x8Var.presentFragment(bv6Var, true);
                break;
        }
    }
}
