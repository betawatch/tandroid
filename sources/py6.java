// default package

import android.media.session.MediaSessionManager;
import android.text.TextUtils;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class py6 extends ly6 {
    @Override // ly6
    public final a07 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        a07 a07Var = new a07();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName == null) {
            tag.j("package shouldn't be null");
            return null;
        }
        if (TextUtils.isEmpty(packageName)) {
            ld6.l("packageName should be nonempty");
            return null;
        }
        a07Var.a = new d07(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
        return a07Var;
    }

    @Override // ly6
    public final void e(a07 a07Var) {
    }
}
