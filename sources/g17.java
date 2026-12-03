// default package

import android.media.session.MediaSessionManager;
import android.text.TextUtils;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
