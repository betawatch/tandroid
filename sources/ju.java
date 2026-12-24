// default package

import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
