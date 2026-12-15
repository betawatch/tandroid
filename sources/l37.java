// default package

import android.media.session.MediaSessionManager;
import android.text.TextUtils;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public class l37 extends k37 {
    @Override // k37
    public final v47 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        v47 v47Var = new v47();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName == null) {
            xad.f("package shouldn't be null");
            return null;
        }
        if (TextUtils.isEmpty(packageName)) {
            gi6.j("packageName should be nonempty");
            return null;
        }
        v47Var.a = new x47(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
        return v47Var;
    }

    @Override // k37
    public final void d(v47 v47Var) {
    }
}
