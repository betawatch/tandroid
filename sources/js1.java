// default package

import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class js1 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pn b;

    public /* synthetic */ js1(pn pnVar, byte b) {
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
