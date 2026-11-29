// default package

import android.graphics.Bitmap;
import java.io.File;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class azc implements vyc {
    public final /* synthetic */ WallpapersListActivity a;

    public azc(WallpapersListActivity wallpapersListActivity) {
        this.a = wallpapersListActivity;
    }

    @Override // vyc
    public final void b(File file, Bitmap bitmap, boolean z) {
        stb stbVar = new stb(new fzc(file, file, ""), bitmap, false);
        stbVar.h1(0L);
        this.a.presentFragment(stbVar, z);
    }

    @Override // vyc
    public final void a() {
    }
}
