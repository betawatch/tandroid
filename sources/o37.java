// default package

import android.media.session.MediaSessionManager;
import android.text.TextUtils;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public class o37 extends n37 {
    @Override // n37
    public final y47 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        y47 y47Var = new y47();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName == null) {
            bbd.f("package shouldn't be null");
            return null;
        }
        if (TextUtils.isEmpty(packageName)) {
            ji6.j("packageName should be nonempty");
            return null;
        }
        y47Var.a = new a57(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
        return y47Var;
    }

    @Override // n37
    public final void d(y47 y47Var) {
    }
}
