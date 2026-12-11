// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class a6c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f6c b;

    public /* synthetic */ a6c(f6c f6cVar, byte b) {
        this.a = b;
        this.b = f6cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        f6c f6cVar = this.b;
        switch (b) {
            case 0:
                new os8((e) f6cVar, 11, false).show();
                break;
            default:
                f6cVar.e.requestFocus();
                am.H3(f6cVar.e);
                break;
        }
    }
}
