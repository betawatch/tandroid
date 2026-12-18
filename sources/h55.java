// default package

import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class h55 implements View.OnFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ EditTextBoldCursor c;

    public /* synthetic */ h55(Object obj, EditTextBoldCursor editTextBoldCursor, byte b) {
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
                m55 m55Var = (m55) obj;
                if (!z) {
                    m55Var.i(editTextBoldCursor.getText().toString());
                }
                m55Var.m();
                if (m55Var.B != z) {
                    m55Var.B = z;
                    m55Var.m.setPadding(0, 0, z ? cm.M(28.0f) : 0, 0);
                    m55Var.o.animate().cancel();
                    ImageView imageView = m55Var.o;
                    if (z) {
                        imageView.setVisibility(0);
                        m55Var.o.setAlpha(0.0f);
                        m55Var.o.setScaleX(0.6f);
                        m55Var.o.setScaleY(0.6f);
                        m55Var.o.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(i83.h).withEndAction(null).start();
                    } else {
                        imageView.animate().alpha(0.0f).scaleX(0.6f).scaleY(0.6f).setDuration(160L).setInterpolator(i83.h).withEndAction(new d55(m55Var, b2)).start();
                    }
                }
                m55Var.l();
                break;
            default:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                passcodeActivity.w.setEditText((co2) editTextBoldCursor);
                passcodeActivity.w.setDispatchBackWhenEmpty(true);
                break;
        }
    }
}
