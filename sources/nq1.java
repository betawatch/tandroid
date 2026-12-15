// default package

import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
