// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
                    bg4.g(e, true);
                    return;
                }
            default:
                ko6 ko6Var = new ko6();
                ko6Var.G = (byte) 2;
                x8Var.presentFragment(ko6Var, true);
                break;
        }
    }
}
