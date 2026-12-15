// default package

import android.media.session.MediaSessionManager;
import android.text.TextUtils;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public class m37 extends i37 {
    @Override // i37
    public final w47 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        w47 w47Var = new w47();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName == null) {
            xad.f("package shouldn't be null");
            return null;
        }
        if (TextUtils.isEmpty(packageName)) {
            gi6.j("packageName should be nonempty");
            return null;
        }
        w47Var.a = new z47(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
        return w47Var;
    }

    @Override // i37
    public final void e(w47 w47Var) {
    }
}
