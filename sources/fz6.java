// default package

import android.media.session.MediaSessionManager;
import android.text.TextUtils;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class fz6 extends bz6 {
    @Override // bz6
    public final p07 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        p07 p07Var = new p07();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName == null) {
            w3d.j("package shouldn't be null");
            return null;
        }
        if (TextUtils.isEmpty(packageName)) {
            no5.i("packageName should be nonempty");
            return null;
        }
        p07Var.a = new s07(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
        return p07Var;
    }

    @Override // bz6
    public final void e(p07 p07Var) {
    }
}
