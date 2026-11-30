// default package

import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class hp1 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ul b;

    public /* synthetic */ hp1(ul ulVar, byte b) {
        this.a = b;
        this.b = ulVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        byte b = this.a;
        ul ulVar = this.b;
        switch (b) {
            case 0:
                ulVar.a();
                break;
            case 1:
                ulVar.a();
                break;
            default:
                ulVar.a();
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        byte b = this.a;
        ul ulVar = this.b;
        switch (b) {
            case 0:
                ulVar.b();
                break;
            case 1:
                ulVar.b();
                break;
            default:
                ulVar.b();
                break;
        }
    }
}
