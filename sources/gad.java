// default package

import android.graphics.Bitmap;
import java.io.File;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class gad implements cad {
    public final /* synthetic */ WallpapersListActivity a;

    public gad(WallpapersListActivity wallpapersListActivity) {
        this.a = wallpapersListActivity;
    }

    @Override // cad
    public final void b(File file, Bitmap bitmap, boolean z) {
        k3c k3cVar = new k3c(new lad(file, file, ""), bitmap, false);
        k3cVar.i1(0L);
        this.a.presentFragment(k3cVar, z);
    }

    @Override // cad
    public final void a() {
    }
}
