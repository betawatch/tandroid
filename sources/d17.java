// default package

import android.media.session.MediaSessionManager;
import android.text.TextUtils;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class d17 extends c17 {
    @Override // c17
    public final n27 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        n27 n27Var = new n27();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName == null) {
            g7d.j("package shouldn't be null");
            return null;
        }
        if (TextUtils.isEmpty(packageName)) {
            nf6.i("packageName should be nonempty");
            return null;
        }
        n27Var.a = new p27(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
        return n27Var;
    }

    @Override // c17
    public final void d(n27 n27Var) {
    }
}
