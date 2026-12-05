// default package

import android.media.session.MediaSessionManager;
import android.text.TextUtils;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class p17 extends o17 {
    @Override // o17
    public final z27 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        z27 z27Var = new z27();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName == null) {
            b8d.i("package shouldn't be null");
            return null;
        }
        if (TextUtils.isEmpty(packageName)) {
            zf6.i("packageName should be nonempty");
            return null;
        }
        z27Var.a = new b37(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
        return z27Var;
    }

    @Override // o17
    public final void d(z27 z27Var) {
    }
}
