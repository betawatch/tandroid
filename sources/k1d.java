// default package

import android.graphics.Bitmap;
import java.io.File;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class k1d implements g1d {
    public final /* synthetic */ WallpapersListActivity a;

    public k1d(WallpapersListActivity wallpapersListActivity) {
        this.a = wallpapersListActivity;
    }

    @Override // g1d
    public final void b(File file, Bitmap bitmap, boolean z) {
        svb svbVar = new svb(new p1d(file, file, ""), bitmap, false);
        svbVar.g1(0L);
        this.a.presentFragment(svbVar, z);
    }

    @Override // g1d
    public final void a() {
    }
}
