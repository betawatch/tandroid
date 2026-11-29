// default package

import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lu implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ bx b;
    public final /* synthetic */ View c;

    public /* synthetic */ lu(bx bxVar, View view) {
        this.b = bxVar;
        this.c = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        View view = this.c;
        bx bxVar = this.b;
        switch (b) {
            case 0:
                view.post(new lu(bxVar, view));
                break;
            default:
                bxVar.J.clear();
                bxVar.L.set(null);
                view.invalidate();
                break;
        }
    }

    public /* synthetic */ lu(View view, bx bxVar) {
        this.c = view;
        this.b = bxVar;
    }
}
