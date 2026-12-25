// default package

import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class lv implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ ay b;
    public final /* synthetic */ View c;

    public /* synthetic */ lv(ay ayVar, View view) {
        this.b = ayVar;
        this.c = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        View view = this.c;
        ay ayVar = this.b;
        switch (b) {
            case 0:
                view.post(new lv(ayVar, view));
                break;
            default:
                ayVar.M.clear();
                ayVar.O.set(null);
                view.invalidate();
                break;
        }
    }

    public /* synthetic */ lv(View view, ay ayVar) {
        this.c = view;
        this.b = ayVar;
    }
}
