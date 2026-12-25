// default package

import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class hs1 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pn b;

    public /* synthetic */ hs1(pn pnVar, byte b) {
        this.a = b;
        this.b = pnVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        byte b = this.a;
        pn pnVar = this.b;
        switch (b) {
            case 0:
                pnVar.a();
                break;
            case 1:
                pnVar.a();
                break;
            default:
                pnVar.a();
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        byte b = this.a;
        pn pnVar = this.b;
        switch (b) {
            case 0:
                pnVar.b();
                break;
            case 1:
                pnVar.b();
                break;
            default:
                pnVar.b();
                break;
        }
    }
}
