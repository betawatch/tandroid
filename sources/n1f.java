// default package

import android.graphics.Bitmap;
import java.io.File;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class n1f implements k1f {
    public final /* synthetic */ WallpapersListActivity a;

    public n1f(WallpapersListActivity wallpapersListActivity) {
        this.a = wallpapersListActivity;
    }

    @Override // k1f
    public final void b(File file, Bitmap bitmap, boolean z) {
        atd atdVar = new atd(new s1f(file, file, ""), bitmap, false);
        atdVar.p1(0L);
        this.a.presentFragment(atdVar, z);
    }

    @Override // k1f
    public final void a() {
    }
}
