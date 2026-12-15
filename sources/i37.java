// default package

import android.media.session.MediaSessionManager;
import android.text.TextUtils;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public class i37 extends h37 {
    @Override // h37
    public final s47 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        s47 s47Var = new s47();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName == null) {
            oad.f("package shouldn't be null");
            return null;
        }
        if (TextUtils.isEmpty(packageName)) {
            ei6.j("packageName should be nonempty");
            return null;
        }
        s47Var.a = new u47(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
        return s47Var;
    }

    @Override // h37
    public final void d(s47 s47Var) {
    }
}
