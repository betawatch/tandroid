// default package

import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class gq1 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cm b;

    public /* synthetic */ gq1(cm cmVar, byte b) {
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
