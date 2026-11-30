// default package

import android.media.session.MediaSessionManager;
import android.text.TextUtils;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class mz6 extends lz6 {
    @Override // lz6
    public final w07 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        w07 w07Var = new w07();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName == null) {
            p4d.j("package shouldn't be null");
            return null;
        }
        if (TextUtils.isEmpty(packageName)) {
            wd6.i("packageName should be nonempty");
            return null;
        }
        w07Var.a = new y07(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
        return w07Var;
    }

    @Override // lz6
    public final void d(w07 w07Var) {
    }
}
