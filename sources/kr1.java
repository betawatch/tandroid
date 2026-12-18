// default package

import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class kr1 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pm b;

    public /* synthetic */ kr1(pm pmVar, byte b) {
        this.a = b;
        this.b = pmVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        byte b = this.a;
        pm pmVar = this.b;
        switch (b) {
            case 0:
                pmVar.a();
                break;
            case 1:
                pmVar.a();
                break;
            default:
                pmVar.a();
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        byte b = this.a;
        pm pmVar = this.b;
        switch (b) {
            case 0:
                pmVar.b();
                break;
            case 1:
                pmVar.b();
                break;
            default:
                pmVar.b();
                break;
        }
    }
}
