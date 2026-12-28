// default package

import android.media.session.MediaSessionManager;
import android.text.TextUtils;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class n37 extends j37 {
    @Override // j37
    public final x47 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        x47 x47Var = new x47();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName == null) {
            i1g.h("package shouldn't be null");
            return null;
        }
        if (TextUtils.isEmpty(packageName)) {
            ji6.l("packageName should be nonempty");
            return null;
        }
        x47Var.a = new a57(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
        return x47Var;
    }

    @Override // j37
    public final void e(x47 x47Var) {
    }
}
