// default package

import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n15 implements View.OnFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ EditTextBoldCursor c;

    public /* synthetic */ n15(Object obj, EditTextBoldCursor editTextBoldCursor, byte b) {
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
                s15 s15Var = (s15) obj;
                if (!z) {
                    s15Var.i(editTextBoldCursor.getText().toString());
                }
                s15Var.m();
                if (s15Var.B != z) {
                    s15Var.B = z;
                    s15Var.m.setPadding(0, 0, z ? bm.M(28.0f) : 0, 0);
                    s15Var.o.animate().cancel();
                    ImageView imageView = s15Var.o;
                    if (z) {
                        imageView.setVisibility(0);
                        s15Var.o.setAlpha(0.0f);
                        s15Var.o.setScaleX(0.6f);
                        s15Var.o.setScaleY(0.6f);
                        s15Var.o.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(a73.h).withEndAction(null).start();
                    } else {
                        imageView.animate().alpha(0.0f).scaleX(0.6f).scaleY(0.6f).setDuration(160L).setInterpolator(a73.h).withEndAction(new j15(s15Var, b2)).start();
                    }
                }
                s15Var.l();
                break;
            default:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                passcodeActivity.w.setEditText((ym2) editTextBoldCursor);
                passcodeActivity.w.setDispatchBackWhenEmpty(true);
                break;
        }
    }
}
