// default package

import android.media.session.MediaSessionManager;
import android.text.TextUtils;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class e17 extends a17 {
    @Override // a17
    public final o27 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        o27 o27Var = new o27();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName == null) {
            g7d.j("package shouldn't be null");
            return null;
        }
        if (TextUtils.isEmpty(packageName)) {
            nf6.i("packageName should be nonempty");
            return null;
        }
        o27Var.a = new r27(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
        return o27Var;
    }

    @Override // a17
    public final void e(o27 o27Var) {
    }
}
