// default package

import android.media.session.MediaSessionManager;
import android.text.TextUtils;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class ja7 extends ia7 {
    @Override // ia7
    public final tb7 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        tb7 tb7Var = new tb7();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName == null) {
            yaf.i("package shouldn't be null");
            return null;
        }
        if (TextUtils.isEmpty(packageName)) {
            po6.j("packageName should be nonempty");
            return null;
        }
        tb7Var.a = new vb7(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
        return tb7Var;
    }

    @Override // ia7
    public final void d(tb7 tb7Var) {
    }
}
