// default package

import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lu implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ ax b;
    public final /* synthetic */ View c;

    public /* synthetic */ lu(ax axVar, View view) {
        this.b = axVar;
        this.c = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        View view = this.c;
        ax axVar = this.b;
        switch (b) {
            case 0:
                view.post(new lu(axVar, view));
                break;
            default:
                axVar.M.clear();
                axVar.O.set(null);
                view.invalidate();
                break;
        }
    }

    public /* synthetic */ lu(View view, ax axVar) {
        this.c = view;
        this.b = axVar;
    }
}
