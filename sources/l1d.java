// default package

import android.graphics.Bitmap;
import java.io.File;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class l1d implements h1d {
    public final /* synthetic */ WallpapersListActivity a;

    public l1d(WallpapersListActivity wallpapersListActivity) {
        this.a = wallpapersListActivity;
    }

    @Override // h1d
    public final void b(File file, Bitmap bitmap, boolean z) {
        uvb uvbVar = new uvb(new q1d(file, file, ""), bitmap, false);
        uvbVar.h1(0L);
        this.a.presentFragment(uvbVar, z);
    }

    @Override // h1d
    public final void a() {
    }
}
