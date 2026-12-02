// default package

import android.graphics.Bitmap;
import java.io.File;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
