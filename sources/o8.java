// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o8 implements ed {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u8 b;

    public /* synthetic */ o8(u8 u8Var, byte b) {
        this.a = b;
        this.b = u8Var;
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        u8 u8Var = this.b;
        switch (b) {
            case 0:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    u8Var.getParentActivity().startActivity(intent);
                    break;
                } catch (Exception e) {
                    zd4.g(e, true);
                    return;
                }
            default:
                xk6 xk6Var = new xk6();
                xk6Var.G = (byte) 2;
                u8Var.presentFragment(xk6Var, true);
                break;
        }
    }
}
