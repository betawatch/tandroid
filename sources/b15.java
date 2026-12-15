// default package

import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b15 implements View.OnFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ EditTextBoldCursor c;

    public /* synthetic */ b15(Object obj, EditTextBoldCursor editTextBoldCursor, byte b) {
        this.a = b;
        this.b = obj;
        this.c = editTextBoldCursor;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        byte b = this.a;
        byte b2 = 1;
        EditTextBoldCursor editTextBoldCursor = this.c;
        Object obj = this.b;
        switch (b) {
            case 0:
                g15 g15Var = (g15) obj;
                if (!z) {
                    g15Var.i(editTextBoldCursor.getText().toString());
                }
                g15Var.m();
                if (g15Var.B != z) {
                    g15Var.B = z;
                    g15Var.m.setPadding(0, 0, z ? bm.M(28.0f) : 0, 0);
                    g15Var.o.animate().cancel();
                    ImageView imageView = g15Var.o;
                    if (z) {
                        imageView.setVisibility(0);
                        g15Var.o.setAlpha(0.0f);
                        g15Var.o.setScaleX(0.6f);
                        g15Var.o.setScaleY(0.6f);
                        g15Var.o.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(f73.h).withEndAction(null).start();
                    } else {
                        imageView.animate().alpha(0.0f).scaleX(0.6f).scaleY(0.6f).setDuration(160L).setInterpolator(f73.h).withEndAction(new x05(g15Var, b2)).start();
                    }
                }
                g15Var.l();
                break;
            default:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                passcodeActivity.w.setEditText((zm2) editTextBoldCursor);
                passcodeActivity.w.setDispatchBackWhenEmpty(true);
                break;
        }
    }
}
