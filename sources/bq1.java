// default package

import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class bq1 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cn b;

    public /* synthetic */ bq1(cn cnVar, byte b) {
        this.a = b;
        this.b = cnVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        byte b = this.a;
        cn cnVar = this.b;
        switch (b) {
            case 0:
                cnVar.a();
                break;
            case 1:
                cnVar.a();
                break;
            default:
                cnVar.a();
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        byte b = this.a;
        cn cnVar = this.b;
        switch (b) {
            case 0:
                cnVar.b();
                break;
            case 1:
                cnVar.b();
                break;
            default:
                cnVar.b();
                break;
        }
    }
}
