// default package

import android.media.session.MediaSessionManager;
import android.text.TextUtils;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public class r47 extends q47 {
    @Override // q47
    public final a67 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        a67 a67Var = new a67();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName == null) {
            hed.e("package shouldn't be null");
            return null;
        }
        if (TextUtils.isEmpty(packageName)) {
            vi6.i("packageName should be nonempty");
            return null;
        }
        a67Var.a = new c67(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
        return a67Var;
    }

    @Override // q47
    public final void d(a67 a67Var) {
    }
}
