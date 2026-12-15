// default package

import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ju implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ yw b;
    public final /* synthetic */ View c;

    public /* synthetic */ ju(yw ywVar, View view) {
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
                view.post(new ju(ywVar, view));
                break;
            default:
                ywVar.J.clear();
                ywVar.L.set(null);
                view.invalidate();
                break;
        }
    }

    public /* synthetic */ ju(View view, yw ywVar) {
        this.c = view;
        this.b = ywVar;
    }
}
