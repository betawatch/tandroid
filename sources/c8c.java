// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c8c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h8c b;

    public /* synthetic */ c8c(h8c h8cVar, byte b) {
        this.a = b;
        this.b = h8cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        h8c h8cVar = this.b;
        switch (b) {
            case 0:
                new st8((e) h8cVar, 11, false).show();
                break;
            default:
                h8cVar.e.requestFocus();
                bm.H3(h8cVar.e);
                break;
        }
    }
}
