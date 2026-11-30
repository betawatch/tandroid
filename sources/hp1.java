// default package

import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class hp1 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tl b;

    public /* synthetic */ hp1(tl tlVar, byte b) {
        this.a = b;
        this.b = tlVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        byte b = this.a;
        tl tlVar = this.b;
        switch (b) {
            case 0:
                tlVar.a();
                break;
            case 1:
                tlVar.a();
                break;
            default:
                tlVar.a();
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        byte b = this.a;
        tl tlVar = this.b;
        switch (b) {
            case 0:
                tlVar.b();
                break;
            case 1:
                tlVar.b();
                break;
            default:
                tlVar.b();
                break;
        }
    }
}
