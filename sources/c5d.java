// default package

import android.graphics.Bitmap;
import java.io.File;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class c5d implements y4d {
    public final /* synthetic */ WallpapersListActivity a;

    public c5d(WallpapersListActivity wallpapersListActivity) {
        this.a = wallpapersListActivity;
    }

    @Override // y4d
    public final void b(File file, Bitmap bitmap, boolean z) {
        dzb dzbVar = new dzb(new h5d(file, file, ""), bitmap, false);
        dzbVar.h1(0L);
        this.a.presentFragment(dzbVar, z);
    }

    @Override // y4d
    public final void a() {
    }
}
