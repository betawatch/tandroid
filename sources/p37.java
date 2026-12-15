// default package

import android.media.session.MediaSessionManager;
import android.text.TextUtils;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public class p37 extends l37 {
    @Override // l37
    public final z47 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        z47 z47Var = new z47();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName == null) {
            bbd.f("package shouldn't be null");
            return null;
        }
        if (TextUtils.isEmpty(packageName)) {
            ji6.j("packageName should be nonempty");
            return null;
        }
        z47Var.a = new c57(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
        return z47Var;
    }

    @Override // l37
    public final void e(z47 z47Var) {
    }
}
