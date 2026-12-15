// default package

import android.media.session.MediaSessionManager;
import android.text.TextUtils;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public class m37 extends l37 {
    @Override // l37
    public final w47 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        w47 w47Var = new w47();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName == null) {
            zad.f("package shouldn't be null");
            return null;
        }
        if (TextUtils.isEmpty(packageName)) {
            hi6.j("packageName should be nonempty");
            return null;
        }
        w47Var.a = new y47(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
        return w47Var;
    }

    @Override // l37
    public final void d(w47 w47Var) {
    }
}
