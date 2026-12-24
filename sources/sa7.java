// default package

import android.media.session.MediaSessionManager;
import android.text.TextUtils;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class sa7 extends oa7 {
    @Override // oa7
    public final cc7 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        cc7 cc7Var = new cc7();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName == null) {
            uod.j("package shouldn't be null");
            return null;
        }
        if (TextUtils.isEmpty(packageName)) {
            wo6.j("packageName should be nonempty");
            return null;
        }
        cc7Var.a = new fc7(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
        return cc7Var;
    }

    @Override // oa7
    public final void e(cc7 cc7Var) {
    }
}
