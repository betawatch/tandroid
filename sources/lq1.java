// default package

import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class lq1 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ om b;

    public /* synthetic */ lq1(om omVar, byte b) {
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
