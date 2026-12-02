// default package

import android.media.session.MediaSessionManager;
import android.text.TextUtils;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public class l07 extends h07 {
    @Override // h07
    public final v17 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        v17 v17Var = new v17();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName == null) {
            u5d.j("package shouldn't be null");
            return null;
        }
        if (TextUtils.isEmpty(packageName)) {
            te6.i("packageName should be nonempty");
            return null;
        }
        v17Var.a = new y17(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
        return v17Var;
    }

    @Override // h07
    public final void e(v17 v17Var) {
    }
}
