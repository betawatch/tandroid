// default package

import android.media.session.MediaSessionManager;
import android.text.TextUtils;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public class s47 extends o47 {
    @Override // o47
    public final b67 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        b67 b67Var = new b67();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName == null) {
            hed.f("package shouldn't be null");
            return null;
        }
        if (TextUtils.isEmpty(packageName)) {
            vi6.i("packageName should be nonempty");
            return null;
        }
        b67Var.a = new e67(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
        return b67Var;
    }

    @Override // o47
    public final void e(b67 b67Var) {
    }
}
