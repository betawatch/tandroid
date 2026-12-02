// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o8 implements md {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u8 b;

    public /* synthetic */ o8(u8 u8Var, byte b) {
        this.a = b;
        this.b = u8Var;
    }

    @Override // md
    public final void n(pd pdVar, int i) {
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
                    ve4.g(e, true);
                    return;
                }
            default:
                sl6 sl6Var = new sl6();
                sl6Var.G = (byte) 2;
                u8Var.presentFragment(sl6Var, true);
                break;
        }
    }
}
