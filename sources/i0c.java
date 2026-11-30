// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i0c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n0c b;

    public /* synthetic */ i0c(n0c n0cVar, byte b) {
        this.a = b;
        this.b = n0cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        n0c n0cVar = this.b;
        switch (b) {
            case 0:
                new an8((e) n0cVar, 11, false).show();
                break;
            default:
                n0cVar.e.requestFocus();
                gl.F3(n0cVar.e);
                break;
        }
    }
}
