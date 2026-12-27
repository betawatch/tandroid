// default package

import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h65 implements View.OnFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ EditTextBoldCursor c;

    public /* synthetic */ h65(Object obj, EditTextBoldCursor editTextBoldCursor, byte b) {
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
                m65 m65Var = (m65) obj;
                if (!z) {
                    m65Var.i(editTextBoldCursor.getText().toString());
                }
                m65Var.m();
                if (m65Var.B != z) {
                    m65Var.B = z;
                    m65Var.m.setPadding(0, 0, z ? an.M(28.0f) : 0, 0);
                    m65Var.o.animate().cancel();
                    ImageView imageView = m65Var.o;
                    if (z) {
                        imageView.setVisibility(0);
                        m65Var.o.setAlpha(0.0f);
                        m65Var.o.setScaleX(0.6f);
                        m65Var.o.setScaleY(0.6f);
                        m65Var.o.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(c93.h).withEndAction(null).start();
                    } else {
                        imageView.animate().alpha(0.0f).scaleX(0.6f).scaleY(0.6f).setDuration(160L).setInterpolator(c93.h).withEndAction(new d65(m65Var, b2)).start();
                    }
                }
                m65Var.l();
                break;
            default:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                passcodeActivity.w.setEditText((vo2) editTextBoldCursor);
                passcodeActivity.w.setDispatchBackWhenEmpty(true);
                break;
        }
    }
}
