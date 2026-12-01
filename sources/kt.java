// default package

import android.view.View;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
