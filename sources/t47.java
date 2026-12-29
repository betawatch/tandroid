// default package

import android.media.session.MediaSessionManager;
import android.text.TextUtils;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class t47 extends s47 {
    @Override // s47
    public final e67 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        e67 e67Var = new e67();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName == null) {
            i3g.j("package shouldn't be null");
            return null;
        }
        if (TextUtils.isEmpty(packageName)) {
            ej6.j("packageName should be nonempty");
            return null;
        }
        e67Var.a = new g67(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
        return e67Var;
    }

    @Override // s47
    public final void d(e67 e67Var) {
    }
}
