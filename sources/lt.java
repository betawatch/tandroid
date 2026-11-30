// default package

import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lt implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ bw b;
    public final /* synthetic */ View c;

    public /* synthetic */ lt(bw bwVar, View view) {
        this.b = bwVar;
        this.c = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        View view = this.c;
        bw bwVar = this.b;
        switch (b) {
            case 0:
                view.post(new lt(bwVar, view));
                break;
            default:
                bwVar.J.clear();
                bwVar.L.set(null);
                view.invalidate();
                break;
        }
    }

    public /* synthetic */ lt(View view, bw bwVar) {
        this.c = view;
        this.b = bwVar;
    }
}
