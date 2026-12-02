// default package

import android.media.session.MediaSessionManager;
import android.text.TextUtils;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
