// default package

import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e15 implements View.OnFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ EditTextBoldCursor c;

    public /* synthetic */ e15(Object obj, EditTextBoldCursor editTextBoldCursor, byte b) {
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
                j15 j15Var = (j15) obj;
                if (!z) {
                    j15Var.i(editTextBoldCursor.getText().toString());
                }
                j15Var.m();
                if (j15Var.B != z) {
                    j15Var.B = z;
                    j15Var.m.setPadding(0, 0, z ? bm.M(28.0f) : 0, 0);
                    j15Var.o.animate().cancel();
                    ImageView imageView = j15Var.o;
                    if (z) {
                        imageView.setVisibility(0);
                        j15Var.o.setAlpha(0.0f);
                        j15Var.o.setScaleX(0.6f);
                        j15Var.o.setScaleY(0.6f);
                        j15Var.o.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(f73.h).withEndAction(null).start();
                    } else {
                        imageView.animate().alpha(0.0f).scaleX(0.6f).scaleY(0.6f).setDuration(160L).setInterpolator(f73.h).withEndAction(new a15(j15Var, b2)).start();
                    }
                }
                j15Var.l();
                break;
            default:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                passcodeActivity.w.setEditText((zm2) editTextBoldCursor);
                passcodeActivity.w.setDispatchBackWhenEmpty(true);
                break;
        }
    }
}
