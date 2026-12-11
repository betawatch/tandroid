// default package

import android.media.session.MediaSessionManager;
import android.text.TextUtils;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class o27 extends k27 {
    @Override // k27
    public final y37 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        y37 y37Var = new y37();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName == null) {
            t8d.i("package shouldn't be null");
            return null;
        }
        if (TextUtils.isEmpty(packageName)) {
            ih6.i("packageName should be nonempty");
            return null;
        }
        y37Var.a = new b47(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
        return y37Var;
    }

    @Override // k27
    public final void e(y37 y37Var) {
    }
}
