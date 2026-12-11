// default package

import android.media.session.MediaSessionManager;
import android.text.TextUtils;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class n27 extends m27 {
    @Override // m27
    public final x37 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        x37 x37Var = new x37();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName == null) {
            t8d.i("package shouldn't be null");
            return null;
        }
        if (TextUtils.isEmpty(packageName)) {
            ih6.i("packageName should be nonempty");
            return null;
        }
        x37Var.a = new z37(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
        return x37Var;
    }

    @Override // m27
    public final void d(x37 x37Var) {
    }
}
