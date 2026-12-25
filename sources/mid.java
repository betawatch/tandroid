// default package

import android.graphics.Bitmap;
import java.io.File;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class mid implements jid {
    public final /* synthetic */ WallpapersListActivity a;

    public mid(WallpapersListActivity wallpapersListActivity) {
        this.a = wallpapersListActivity;
    }

    @Override // jid
    public final void b(File file, Bitmap bitmap, boolean z) {
        y9c y9cVar = new y9c(new rid(file, file, ""), bitmap, false);
        y9cVar.p1(0L);
        this.a.presentFragment(y9cVar, z);
    }

    @Override // jid
    public final void a() {
    }
}
