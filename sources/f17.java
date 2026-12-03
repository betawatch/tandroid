// default package

import android.media.session.MediaSessionManager;
import android.text.TextUtils;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public class f17 extends b17 {
    @Override // b17
    public final p27 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        p27 p27Var = new p27();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName == null) {
            h7d.j("package shouldn't be null");
            return null;
        }
        if (TextUtils.isEmpty(packageName)) {
            of6.i("packageName should be nonempty");
            return null;
        }
        p27Var.a = new s27(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
        return p27Var;
    }

    @Override // b17
    public final void e(p27 p27Var) {
    }
}
