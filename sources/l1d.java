// default package

import android.graphics.Bitmap;
import java.io.File;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
