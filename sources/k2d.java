// default package

import android.graphics.Bitmap;
import java.io.File;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class k2d implements g2d {
    public final /* synthetic */ WallpapersListActivity a;

    public k2d(WallpapersListActivity wallpapersListActivity) {
        this.a = wallpapersListActivity;
    }

    @Override // g2d
    public final void b(File file, Bitmap bitmap, boolean z) {
        mwb mwbVar = new mwb(new p2d(file, file, ""), bitmap, false);
        mwbVar.h1(0L);
        this.a.presentFragment(mwbVar, z);
    }

    @Override // g2d
    public final void a() {
    }
}
