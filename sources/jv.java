// default package

import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jv implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ yx b;
    public final /* synthetic */ View c;

    public /* synthetic */ jv(yx yxVar, View view) {
        this.b = yxVar;
        this.c = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        View view = this.c;
        yx yxVar = this.b;
        switch (b) {
            case 0:
                view.post(new jv(yxVar, view));
                break;
            default:
                yxVar.M.clear();
                yxVar.O.set(null);
                view.invalidate();
                break;
        }
    }

    public /* synthetic */ jv(View view, yx yxVar) {
        this.c = view;
        this.b = yxVar;
    }
}
