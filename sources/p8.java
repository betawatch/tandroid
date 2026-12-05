// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p8 implements nd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v8 b;

    public /* synthetic */ p8(v8 v8Var, byte b) {
        this.a = b;
        this.b = v8Var;
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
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
                    ef4.g(e, true);
                    return;
                }
            default:
                dm6 dm6Var = new dm6();
                dm6Var.G = (byte) 2;
                v8Var.presentFragment(dm6Var, true);
                break;
        }
    }
}
