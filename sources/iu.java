// default package

import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class iu implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ xw b;
    public final /* synthetic */ View c;

    public /* synthetic */ iu(xw xwVar, View view) {
        this.b = xwVar;
        this.c = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        View view = this.c;
        xw xwVar = this.b;
        switch (b) {
            case 0:
                view.post(new iu(xwVar, view));
                break;
            default:
                xwVar.J.clear();
                xwVar.L.set(null);
                view.invalidate();
                break;
        }
    }

    public /* synthetic */ iu(View view, xw xwVar) {
        this.c = view;
        this.b = xwVar;
    }
}
