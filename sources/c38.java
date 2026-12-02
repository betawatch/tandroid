// default package

import android.animation.ValueAnimator;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c38 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o38 b;

    public /* synthetic */ c38(o38 o38Var, byte b) {
        this.a = b;
        this.b = o38Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        o38 o38Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = o38Var.r;
                if (!o38Var.Q && o38Var.isAttachedToWindow() && o38Var.y.getVisibility() != 0 && editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    gl.F3(editTextBoldCursor);
                    break;
                }
                break;
            default:
                ValueAnimator ofFloat = ValueAnimator.ofFloat(o38Var.b0, 0.0f);
                o38Var.T = ofFloat;
                ofFloat.addUpdateListener(new d38(o38Var, (byte) 0));
                ofFloat.addListener(new fd5((Object) o38Var, (byte) 25));
                ofFloat.setDuration(420L);
                ofFloat.setInterpolator(q53.h);
                ofFloat.start();
                break;
        }
    }
}
