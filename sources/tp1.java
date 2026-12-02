// default package

import android.view.View;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class tp1 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tl b;

    public /* synthetic */ tp1(tl tlVar, byte b) {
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
