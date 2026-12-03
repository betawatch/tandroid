// default package

import android.media.session.MediaSessionManager;
import android.text.TextUtils;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public class g17 extends c17 {
    @Override // c17
    public final q27 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        q27 q27Var = new q27();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName == null) {
            h7d.j("package shouldn't be null");
            return null;
        }
        if (TextUtils.isEmpty(packageName)) {
            pf6.i("packageName should be nonempty");
            return null;
        }
        q27Var.a = new t27(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
        return q27Var;
    }

    @Override // c17
    public final void e(q27 q27Var) {
    }
}
