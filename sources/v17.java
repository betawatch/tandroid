// default package

import android.media.session.MediaSessionManager;
import android.text.TextUtils;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class v17 extends u17 {
    @Override // u17
    public final f37 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        f37 f37Var = new f37();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName == null) {
            i8d.i("package shouldn't be null");
            return null;
        }
        if (TextUtils.isEmpty(packageName)) {
            eg6.i("packageName should be nonempty");
            return null;
        }
        f37Var.a = new h37(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
        return f37Var;
    }

    @Override // u17
    public final void d(f37 f37Var) {
    }
}
