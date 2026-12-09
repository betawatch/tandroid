// default package

import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iu implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ yw b;
    public final /* synthetic */ View c;

    public /* synthetic */ iu(yw ywVar, View view) {
        this.b = ywVar;
        this.c = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        View view = this.c;
        yw ywVar = this.b;
        switch (b) {
            case 0:
                view.post(new iu(ywVar, view));
                break;
            default:
                ywVar.J.clear();
                ywVar.L.set(null);
                view.invalidate();
                break;
        }
    }

    public /* synthetic */ iu(View view, yw ywVar) {
        this.c = view;
        this.b = ywVar;
    }
}
