// default package

import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class rq1 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ om b;

    public /* synthetic */ rq1(om omVar, byte b) {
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
