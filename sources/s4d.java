// default package

import android.graphics.Bitmap;
import java.io.File;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class s4d implements o4d {
    public final /* synthetic */ WallpapersListActivity a;

    public s4d(WallpapersListActivity wallpapersListActivity) {
        this.a = wallpapersListActivity;
    }

    @Override // o4d
    public final void b(File file, Bitmap bitmap, boolean z) {
        zyb zybVar = new zyb(new x4d(file, file, ""), bitmap, false);
        zybVar.i1(0L);
        this.a.presentFragment(zybVar, z);
    }

    @Override // o4d
    public final void a() {
    }
}
