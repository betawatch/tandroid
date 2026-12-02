// default package

import android.media.session.MediaSessionManager;
import android.text.TextUtils;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public class e17 extends d17 {
    @Override // d17
    public final o27 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        o27 o27Var = new o27();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName == null) {
            h7d.j("package shouldn't be null");
            return null;
        }
        if (TextUtils.isEmpty(packageName)) {
            of6.i("packageName should be nonempty");
            return null;
        }
        o27Var.a = new q27(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
        return o27Var;
    }

    @Override // d17
    public final void d(o27 o27Var) {
    }
}
