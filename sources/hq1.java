// default package

import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
