// default package

import android.media.session.MediaSessionManager;
import android.text.TextUtils;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class m37 extends l37 {
    @Override // l37
    public final w47 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        w47 w47Var = new w47();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName == null) {
            i1g.h("package shouldn't be null");
            return null;
        }
        if (TextUtils.isEmpty(packageName)) {
            ji6.l("packageName should be nonempty");
            return null;
        }
        w47Var.a = new y47(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
        return w47Var;
    }

    @Override // l37
    public final void d(w47 w47Var) {
    }
}
