// default package

import android.media.session.MediaSessionManager;
import android.text.TextUtils;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public class j37 extends f37 {
    @Override // f37
    public final t47 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        t47 t47Var = new t47();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName == null) {
            oad.f("package shouldn't be null");
            return null;
        }
        if (TextUtils.isEmpty(packageName)) {
            ei6.j("packageName should be nonempty");
            return null;
        }
        t47Var.a = new w47(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
        return t47Var;
    }

    @Override // f37
    public final void e(t47 t47Var) {
    }
}
