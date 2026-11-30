// default package

import android.media.session.MediaSessionManager;
import android.text.TextUtils;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class ly6 extends ky6 {
    @Override // ky6
    public final vz6 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        vz6 vz6Var = new vz6();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName == null) {
            m6d.h("package shouldn't be null");
            return null;
        }
        if (TextUtils.isEmpty(packageName)) {
            kr5.i("packageName should be nonempty");
            return null;
        }
        vz6Var.a = new xz6(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
        return vz6Var;
    }

    @Override // ky6
    public final void d(vz6 vz6Var) {
    }
}
