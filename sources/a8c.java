// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a8c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f8c b;

    public /* synthetic */ a8c(f8c f8cVar, byte b) {
        this.a = b;
        this.b = f8cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        f8c f8cVar = this.b;
        switch (b) {
            case 0:
                new rt8((e) f8cVar, 11, false).show();
                break;
            default:
                f8cVar.e.requestFocus();
                bm.H3(f8cVar.e);
                break;
        }
    }
}
