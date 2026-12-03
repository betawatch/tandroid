// default package

import android.media.session.MediaSessionManager;
import android.text.TextUtils;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public class f17 extends e17 {
    @Override // e17
    public final p27 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        p27 p27Var = new p27();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName == null) {
            h7d.j("package shouldn't be null");
            return null;
        }
        if (TextUtils.isEmpty(packageName)) {
            pf6.i("packageName should be nonempty");
            return null;
        }
        p27Var.a = new r27(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
        return p27Var;
    }

    @Override // e17
    public final void d(p27 p27Var) {
    }
}
