// default package

import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
