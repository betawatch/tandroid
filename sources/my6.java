// default package

import android.media.session.MediaSessionManager;
import android.text.TextUtils;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class my6 extends iy6 {
    @Override // iy6
    public final wz6 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        wz6 wz6Var = new wz6();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName == null) {
            m6d.h("package shouldn't be null");
            return null;
        }
        if (TextUtils.isEmpty(packageName)) {
            kr5.i("packageName should be nonempty");
            return null;
        }
        wz6Var.a = new zz6(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
        return wz6Var;
    }

    @Override // iy6
    public final void e(wz6 wz6Var) {
    }
}
