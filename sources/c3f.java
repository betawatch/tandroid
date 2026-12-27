// default package

import android.graphics.Bitmap;
import java.io.File;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class c3f implements z2f {
    public final /* synthetic */ WallpapersListActivity a;

    public c3f(WallpapersListActivity wallpapersListActivity) {
        this.a = wallpapersListActivity;
    }

    @Override // z2f
    public final void b(File file, Bitmap bitmap, boolean z) {
        jud judVar = new jud(new h3f(file, file, ""), bitmap, false);
        judVar.p1(0L);
        this.a.presentFragment(judVar, z);
    }

    @Override // z2f
    public final void a() {
    }
}
