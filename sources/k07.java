// default package

import android.media.session.MediaSessionManager;
import android.text.TextUtils;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public class k07 extends j07 {
    @Override // j07
    public final u17 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        u17 u17Var = new u17();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName == null) {
            u5d.j("package shouldn't be null");
            return null;
        }
        if (TextUtils.isEmpty(packageName)) {
            te6.i("packageName should be nonempty");
            return null;
        }
        u17Var.a = new w17(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
        return u17Var;
    }

    @Override // j07
    public final void d(u17 u17Var) {
    }
}
