// default package

import android.media.session.MediaSessionManager;
import android.text.TextUtils;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class oy6 extends ny6 {
    @Override // ny6
    public final zz6 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        zz6 zz6Var = new zz6();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName == null) {
            tag.j("package shouldn't be null");
            return null;
        }
        if (TextUtils.isEmpty(packageName)) {
            ld6.l("packageName should be nonempty");
            return null;
        }
        zz6Var.a = new b07(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
        return zz6Var;
    }

    @Override // ny6
    public final void d(zz6 zz6Var) {
    }
}
