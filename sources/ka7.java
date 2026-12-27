// default package

import android.media.session.MediaSessionManager;
import android.text.TextUtils;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class ka7 extends ga7 {
    @Override // ga7
    public final ub7 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        ub7 ub7Var = new ub7();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName == null) {
            yaf.i("package shouldn't be null");
            return null;
        }
        if (TextUtils.isEmpty(packageName)) {
            po6.j("packageName should be nonempty");
            return null;
        }
        ub7Var.a = new xb7(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
        return ub7Var;
    }

    @Override // ga7
    public final void e(ub7 ub7Var) {
    }
}
