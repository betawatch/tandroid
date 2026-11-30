// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p1c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u1c b;

    public /* synthetic */ p1c(u1c u1cVar, byte b) {
        this.a = b;
        this.b = u1cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        u1c u1cVar = this.b;
        switch (b) {
            case 0:
                new io8((e) u1cVar, 11, false).show();
                break;
            default:
                u1cVar.e.requestFocus();
                hl.F3(u1cVar.e);
                break;
        }
    }
}
