// default package

import android.media.session.MediaSessionManager;
import android.text.TextUtils;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class v07 extends u07 {
    @Override // u07
    public final h27 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        h27 h27Var = new h27();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName == null) {
            scg.i("package shouldn't be null");
            return null;
        }
        if (TextUtils.isEmpty(packageName)) {
            qf6.j("packageName should be nonempty");
            return null;
        }
        h27Var.a = new j27(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
        return h27Var;
    }

    @Override // u07
    public final void d(h27 h27Var) {
    }
}
