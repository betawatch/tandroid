// default package

import android.graphics.Bitmap;
import java.io.File;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class j2d implements f2d {
    public final /* synthetic */ WallpapersListActivity a;

    public j2d(WallpapersListActivity wallpapersListActivity) {
        this.a = wallpapersListActivity;
    }

    @Override // f2d
    public final void b(File file, Bitmap bitmap, boolean z) {
        mwb mwbVar = new mwb(new o2d(file, file, ""), bitmap, false);
        mwbVar.h1(0L);
        this.a.presentFragment(mwbVar, z);
    }

    @Override // f2d
    public final void a() {
    }
}
