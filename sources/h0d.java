// default package

import android.graphics.Bitmap;
import java.io.File;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class h0d implements d0d {
    public final /* synthetic */ WallpapersListActivity a;

    public h0d(WallpapersListActivity wallpapersListActivity) {
        this.a = wallpapersListActivity;
    }

    @Override // d0d
    public final void b(File file, Bitmap bitmap, boolean z) {
        nub nubVar = new nub(new m0d(file, file, ""), bitmap, false);
        nubVar.g1(0L);
        this.a.presentFragment(nubVar, z);
    }

    @Override // d0d
    public final void a() {
    }
}
