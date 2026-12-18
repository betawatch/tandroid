// default package

import android.media.session.MediaSessionManager;
import android.text.TextUtils;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class g97 extends c97 {
    @Override // c97
    public final pa7 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        pa7 pa7Var = new pa7();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName == null) {
            ild.c("package shouldn't be null");
            return null;
        }
        if (TextUtils.isEmpty(packageName)) {
            nn6.k("packageName should be nonempty");
            return null;
        }
        pa7Var.a = new sa7(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
        return pa7Var;
    }

    @Override // c97
    public final void e(pa7 pa7Var) {
    }
}
