// default package

import android.media.session.MediaSessionManager;
import android.text.TextUtils;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class f97 extends e97 {
    @Override // e97
    public final oa7 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        oa7 oa7Var = new oa7();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName == null) {
            ild.c("package shouldn't be null");
            return null;
        }
        if (TextUtils.isEmpty(packageName)) {
            nn6.k("packageName should be nonempty");
            return null;
        }
        oa7Var.a = new qa7(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
        return oa7Var;
    }

    @Override // e97
    public final void d(oa7 oa7Var) {
    }
}
