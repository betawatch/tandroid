// default package

import android.media.session.MediaSessionManager;
import android.text.TextUtils;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public class n37 extends j37 {
    @Override // j37
    public final x47 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        x47 x47Var = new x47();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName == null) {
            zad.f("package shouldn't be null");
            return null;
        }
        if (TextUtils.isEmpty(packageName)) {
            hi6.j("packageName should be nonempty");
            return null;
        }
        x47Var.a = new a57(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
        return x47Var;
    }

    @Override // j37
    public final void e(x47 x47Var) {
    }
}
