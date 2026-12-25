// default package

import android.media.session.MediaSessionManager;
import android.text.TextUtils;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class da7 extends z97 {
    @Override // z97
    public final nb7 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        nb7 nb7Var = new nb7();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName == null) {
            pod.j("package shouldn't be null");
            return null;
        }
        if (TextUtils.isEmpty(packageName)) {
            to6.k("packageName should be nonempty");
            return null;
        }
        nb7Var.a = new qb7(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
        return nb7Var;
    }

    @Override // z97
    public final void e(nb7 nb7Var) {
    }
}
