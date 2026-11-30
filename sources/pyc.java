// default package

import android.graphics.Bitmap;
import java.io.File;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class pyc implements lyc {
    public final /* synthetic */ WallpapersListActivity a;

    public pyc(WallpapersListActivity wallpapersListActivity) {
        this.a = wallpapersListActivity;
    }

    @Override // lyc
    public final void b(File file, Bitmap bitmap, boolean z) {
        ftb ftbVar = new ftb(new vyc(file, file, ""), bitmap, false);
        ftbVar.g1(0L);
        this.a.presentFragment(ftbVar, z);
    }

    @Override // lyc
    public final void a() {
    }
}
