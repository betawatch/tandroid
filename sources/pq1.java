// default package

import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class pq1 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nm b;

    public /* synthetic */ pq1(nm nmVar, byte b) {
        this.a = b;
        this.b = nmVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        byte b = this.a;
        nm nmVar = this.b;
        switch (b) {
            case 0:
                nmVar.a();
                break;
            case 1:
                nmVar.a();
                break;
            default:
                nmVar.a();
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        byte b = this.a;
        nm nmVar = this.b;
        switch (b) {
            case 0:
                nmVar.b();
                break;
            case 1:
                nmVar.b();
                break;
            default:
                nmVar.b();
                break;
        }
    }
}
