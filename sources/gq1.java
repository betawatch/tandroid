// default package

import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class gq1 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bm b;

    public /* synthetic */ gq1(bm bmVar, byte b) {
        this.a = b;
        this.b = bmVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        byte b = this.a;
        bm bmVar = this.b;
        switch (b) {
            case 0:
                bmVar.a();
                break;
            case 1:
                bmVar.a();
                break;
            default:
                bmVar.a();
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        byte b = this.a;
        bm bmVar = this.b;
        switch (b) {
            case 0:
                bmVar.b();
                break;
            case 1:
                bmVar.b();
                break;
            default:
                bmVar.b();
                break;
        }
    }
}
