// default package

import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class nq1 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ om b;

    public /* synthetic */ nq1(om omVar, byte b) {
        this.a = b;
        this.b = omVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        byte b = this.a;
        om omVar = this.b;
        switch (b) {
            case 0:
                omVar.a();
                break;
            case 1:
                omVar.a();
                break;
            default:
                omVar.a();
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        byte b = this.a;
        om omVar = this.b;
        switch (b) {
            case 0:
                omVar.b();
                break;
            case 1:
                omVar.b();
                break;
            default:
                omVar.b();
                break;
        }
    }
}
