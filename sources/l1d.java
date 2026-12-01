// default package

import android.graphics.Bitmap;
import java.io.File;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
