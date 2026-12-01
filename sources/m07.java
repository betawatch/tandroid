// default package

import android.media.session.MediaSessionManager;
import android.text.TextUtils;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class m07 extends i07 {
    @Override // i07
    public final w17 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        w17 w17Var = new w17();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName == null) {
            s5d.j("package shouldn't be null");
            return null;
        }
        if (TextUtils.isEmpty(packageName)) {
            ue6.j("packageName should be nonempty");
            return null;
        }
        w17Var.a = new z17(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
        return w17Var;
    }

    @Override // i07
    public final void e(w17 w17Var) {
    }
}
