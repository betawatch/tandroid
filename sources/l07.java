// default package

import android.media.session.MediaSessionManager;
import android.text.TextUtils;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
