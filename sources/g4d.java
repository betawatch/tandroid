// default package

import android.graphics.Bitmap;
import java.io.File;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class g4d implements d4d {
    public final /* synthetic */ WallpapersListActivity a;

    public g4d(WallpapersListActivity wallpapersListActivity) {
        this.a = wallpapersListActivity;
    }

    @Override // d4d
    public final void b(File file, Bitmap bitmap, boolean z) {
        jyb jybVar = new jyb(new l4d(file, file, ""), bitmap, false);
        jybVar.h1(0L);
        this.a.presentFragment(jybVar, z);
    }

    @Override // d4d
    public final void a() {
    }
}
