// default package

import android.graphics.Bitmap;
import java.io.File;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class hhd implements dhd {
    public final /* synthetic */ WallpapersListActivity a;

    public hhd(WallpapersListActivity wallpapersListActivity) {
        this.a = wallpapersListActivity;
    }

    @Override // dhd
    public final void b(File file, Bitmap bitmap, boolean z) {
        f9c f9cVar = new f9c(new mhd(file, file, ""), bitmap, false);
        f9cVar.p1(0L);
        this.a.presentFragment(f9cVar, z);
    }

    @Override // dhd
    public final void a() {
    }
}
