// default package

import android.media.session.MediaSessionManager;
import android.text.TextUtils;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class q17 extends m17 {
    @Override // m17
    public final a37 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        a37 a37Var = new a37();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName == null) {
            b8d.i("package shouldn't be null");
            return null;
        }
        if (TextUtils.isEmpty(packageName)) {
            zf6.i("packageName should be nonempty");
            return null;
        }
        a37Var.a = new d37(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
        return a37Var;
    }

    @Override // m17
    public final void e(a37 a37Var) {
    }
}
