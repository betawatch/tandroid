// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g6c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l6c b;

    public /* synthetic */ g6c(l6c l6cVar, byte b) {
        this.a = b;
        this.b = l6cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        l6c l6cVar = this.b;
        switch (b) {
            case 0:
                new ys8((e) l6cVar, 11, false).show();
                break;
            default:
                l6cVar.e.requestFocus();
                bm.H3(l6cVar.e);
                break;
        }
    }
}
