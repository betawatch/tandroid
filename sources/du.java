// default package

import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class du implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ tw b;
    public final /* synthetic */ View c;

    public /* synthetic */ du(tw twVar, View view) {
        this.b = twVar;
        this.c = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        View view = this.c;
        tw twVar = this.b;
        switch (b) {
            case 0:
                view.post(new du(twVar, view));
                break;
            default:
                twVar.J.clear();
                twVar.L.set(null);
                view.invalidate();
                break;
        }
    }

    public /* synthetic */ du(View view, tw twVar) {
        this.c = view;
        this.b = twVar;
    }
}
