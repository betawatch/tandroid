// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class p8 implements re {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v8 b;

    public /* synthetic */ p8(v8 v8Var, byte b) {
        this.a = b;
        this.b = v8Var;
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        v8 v8Var = this.b;
        switch (b) {
            case 0:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    v8Var.getParentActivity().startActivity(intent);
                    break;
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
            default:
                kp6 kp6Var = new kp6();
                kp6Var.J = (byte) 2;
                v8Var.presentFragment(kp6Var, true);
                break;
        }
    }
}
