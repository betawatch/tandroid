// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e8c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j8c b;

    public /* synthetic */ e8c(j8c j8cVar, byte b) {
        this.a = b;
        this.b = j8cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        j8c j8cVar = this.b;
        switch (b) {
            case 0:
                new ut8((e) j8cVar, 11, false).show();
                break;
            default:
                j8cVar.e.requestFocus();
                bm.H3(j8cVar.e);
                break;
        }
    }
}
