// default package

import android.graphics.Bitmap;
import java.io.File;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class l6d implements h6d {
    public final /* synthetic */ WallpapersListActivity a;

    public l6d(WallpapersListActivity wallpapersListActivity) {
        this.a = wallpapersListActivity;
    }

    @Override // h6d
    public final void b(File file, Bitmap bitmap, boolean z) {
        p0c p0cVar = new p0c(new q6d(file, file, ""), bitmap, false);
        p0cVar.i1(0L);
        this.a.presentFragment(p0cVar, z);
    }

    @Override // h6d
    public final void a() {
    }
}
