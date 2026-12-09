// default package

import android.media.session.MediaSessionManager;
import android.text.TextUtils;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class a37 extends w27 {
    @Override // w27
    public final k47 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        k47 k47Var = new k47();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName == null) {
            c9d.i("package shouldn't be null");
            return null;
        }
        if (TextUtils.isEmpty(packageName)) {
            jh6.j("packageName should be nonempty");
            return null;
        }
        k47Var.a = new n47(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
        return k47Var;
    }

    @Override // w27
    public final void e(k47 k47Var) {
    }
}
