// default package

import android.view.View;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kt implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ aw b;
    public final /* synthetic */ View c;

    public /* synthetic */ kt(aw awVar, View view) {
        this.b = awVar;
        this.c = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        View view = this.c;
        aw awVar = this.b;
        switch (b) {
            case 0:
                view.post(new kt(awVar, view));
                break;
            default:
                awVar.J.clear();
                awVar.L.set(null);
                view.invalidate();
                break;
        }
    }

    public /* synthetic */ kt(View view, aw awVar) {
        this.c = view;
        this.b = awVar;
    }
}
