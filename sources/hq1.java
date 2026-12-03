// default package

import android.view.View;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class hq1 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cm b;

    public /* synthetic */ hq1(cm cmVar, byte b) {
        this.a = b;
        this.b = cmVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        byte b = this.a;
        cm cmVar = this.b;
        switch (b) {
            case 0:
                cmVar.a();
                break;
            case 1:
                cmVar.a();
                break;
            default:
                cmVar.a();
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        byte b = this.a;
        cm cmVar = this.b;
        switch (b) {
            case 0:
                cmVar.b();
                break;
            case 1:
                cmVar.b();
                break;
            default:
                cmVar.b();
                break;
        }
    }
}
