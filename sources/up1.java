// default package

import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class up1 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cn b;

    public /* synthetic */ up1(cn cnVar, byte b) {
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
