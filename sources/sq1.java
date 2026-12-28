// default package

import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class sq1 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ an b;

    public /* synthetic */ sq1(an anVar, byte b) {
        this.a = b;
        this.b = anVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        byte b = this.a;
        an anVar = this.b;
        switch (b) {
            case 0:
                anVar.a();
                break;
            case 1:
                anVar.a();
                break;
            default:
                anVar.a();
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        byte b = this.a;
        an anVar = this.b;
        switch (b) {
            case 0:
                anVar.b();
                break;
            case 1:
                anVar.b();
                break;
            default:
                anVar.b();
                break;
        }
    }
}
