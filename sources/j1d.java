// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j1d implements ed, rvb {
    public final /* synthetic */ WallpapersListActivity a;

    public /* synthetic */ j1d(WallpapersListActivity wallpapersListActivity) {
        this.a = wallpapersListActivity;
    }

    @Override // rvb
    public final void a(TLRPC.WallPaper wallPaper) {
        this.a.removeSelfFromStack();
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        this.a.B0();
    }
}
