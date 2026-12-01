// default package

import android.media.session.MediaSessionManager;
import android.text.TextUtils;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class l07 extends k07 {
    @Override // k07
    public final v17 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        v17 v17Var = new v17();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName == null) {
            s5d.j("package shouldn't be null");
            return null;
        }
        if (TextUtils.isEmpty(packageName)) {
            ue6.j("packageName should be nonempty");
            return null;
        }
        v17Var.a = new x17(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
        return v17Var;
    }

    @Override // k07
    public final void d(v17 v17Var) {
    }
}
