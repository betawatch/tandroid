// default package

import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class fq1 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ um b;

    public /* synthetic */ fq1(um umVar, byte b) {
        this.a = b;
        this.b = umVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        byte b = this.a;
        um umVar = this.b;
        switch (b) {
            case 0:
                umVar.a();
                break;
            case 1:
                umVar.a();
                break;
            default:
                umVar.a();
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        byte b = this.a;
        um umVar = this.b;
        switch (b) {
            case 0:
                umVar.b();
                break;
            case 1:
                umVar.b();
                break;
            default:
                umVar.b();
                break;
        }
    }
}
