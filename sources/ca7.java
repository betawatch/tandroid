// default package

import android.media.session.MediaSessionManager;
import android.text.TextUtils;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class ca7 extends ba7 {
    @Override // ba7
    public final mb7 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        mb7 mb7Var = new mb7();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName == null) {
            pod.j("package shouldn't be null");
            return null;
        }
        if (TextUtils.isEmpty(packageName)) {
            to6.k("packageName should be nonempty");
            return null;
        }
        mb7Var.a = new ob7(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
        return mb7Var;
    }

    @Override // ba7
    public final void d(mb7 mb7Var) {
    }
}
