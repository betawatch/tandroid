// default package

import android.media.session.MediaSessionManager;
import android.text.TextUtils;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
