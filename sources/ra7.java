// default package

import android.media.session.MediaSessionManager;
import android.text.TextUtils;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class ra7 extends qa7 {
    @Override // qa7
    public final bc7 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        bc7 bc7Var = new bc7();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName == null) {
            uod.j("package shouldn't be null");
            return null;
        }
        if (TextUtils.isEmpty(packageName)) {
            wo6.j("packageName should be nonempty");
            return null;
        }
        bc7Var.a = new dc7(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
        return bc7Var;
    }

    @Override // qa7
    public final void d(bc7 bc7Var) {
    }
}
