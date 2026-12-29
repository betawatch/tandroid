// default package

import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class uq1 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ an b;

    public /* synthetic */ uq1(an anVar, byte b) {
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
