// default package

import android.graphics.Bitmap;
import java.io.File;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class k2d implements g2d {
    public final /* synthetic */ WallpapersListActivity a;

    public k2d(WallpapersListActivity wallpapersListActivity) {
        this.a = wallpapersListActivity;
    }

    @Override // g2d
    public final void b(File file, Bitmap bitmap, boolean z) {
        nwb nwbVar = new nwb(new p2d(file, file, ""), bitmap, false);
        nwbVar.h1(0L);
        this.a.presentFragment(nwbVar, z);
    }

    @Override // g2d
    public final void a() {
    }
}
