// default package

import android.media.session.MediaSessionManager;
import android.text.TextUtils;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class nz6 extends jz6 {
    @Override // jz6
    public final x07 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        x07 x07Var = new x07();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName == null) {
            p4d.j("package shouldn't be null");
            return null;
        }
        if (TextUtils.isEmpty(packageName)) {
            wd6.i("packageName should be nonempty");
            return null;
        }
        x07Var.a = new a17(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
        return x07Var;
    }

    @Override // jz6
    public final void e(x07 x07Var) {
    }
}
