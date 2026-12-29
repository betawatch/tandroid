// default package

import android.media.session.MediaSessionManager;
import android.text.TextUtils;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class u47 extends q47 {
    @Override // q47
    public final f67 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        f67 f67Var = new f67();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName == null) {
            i3g.j("package shouldn't be null");
            return null;
        }
        if (TextUtils.isEmpty(packageName)) {
            ej6.j("packageName should be nonempty");
            return null;
        }
        f67Var.a = new i67(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
        return f67Var;
    }

    @Override // q47
    public final void e(f67 f67Var) {
    }
}
