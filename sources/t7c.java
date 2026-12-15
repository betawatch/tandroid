// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t7c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y7c b;

    public /* synthetic */ t7c(y7c y7cVar, byte b) {
        this.a = b;
        this.b = y7cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        y7c y7cVar = this.b;
        switch (b) {
            case 0:
                new ot8((e) y7cVar, 11, false).show();
                break;
            default:
                y7cVar.e.requestFocus();
                bm.H3(y7cVar.e);
                break;
        }
    }
}
