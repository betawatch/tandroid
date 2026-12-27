// default package

import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ds1 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nn b;

    public /* synthetic */ ds1(nn nnVar, byte b) {
        this.a = b;
        this.b = nnVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        byte b = this.a;
        nn nnVar = this.b;
        switch (b) {
            case 0:
                nnVar.a();
                break;
            case 1:
                nnVar.a();
                break;
            default:
                nnVar.a();
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        byte b = this.a;
        nn nnVar = this.b;
        switch (b) {
            case 0:
                nnVar.b();
                break;
            case 1:
                nnVar.b();
                break;
            default:
                nnVar.b();
                break;
        }
    }
}
