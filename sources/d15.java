// default package

import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d15 implements View.OnFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ EditTextBoldCursor c;

    public /* synthetic */ d15(Object obj, EditTextBoldCursor editTextBoldCursor, byte b) {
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
                i15 i15Var = (i15) obj;
                if (!z) {
                    i15Var.i(editTextBoldCursor.getText().toString());
                }
                i15Var.m();
                if (i15Var.B != z) {
                    i15Var.B = z;
                    i15Var.m.setPadding(0, 0, z ? bm.M(28.0f) : 0, 0);
                    i15Var.o.animate().cancel();
                    ImageView imageView = i15Var.o;
                    if (z) {
                        imageView.setVisibility(0);
                        i15Var.o.setAlpha(0.0f);
                        i15Var.o.setScaleX(0.6f);
                        i15Var.o.setScaleY(0.6f);
                        i15Var.o.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(f73.h).withEndAction(null).start();
                    } else {
                        imageView.animate().alpha(0.0f).scaleX(0.6f).scaleY(0.6f).setDuration(160L).setInterpolator(f73.h).withEndAction(new z05(i15Var, b2)).start();
                    }
                }
                i15Var.l();
                break;
            default:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                passcodeActivity.w.setEditText((zm2) editTextBoldCursor);
                passcodeActivity.w.setDispatchBackWhenEmpty(true);
                break;
        }
    }
}
