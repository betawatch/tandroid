// default package

import android.graphics.Bitmap;
import java.io.File;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
