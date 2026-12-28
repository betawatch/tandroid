// default package

import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g25 implements View.OnFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ EditTextBoldCursor c;

    public /* synthetic */ g25(Object obj, EditTextBoldCursor editTextBoldCursor, byte b) {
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
                m25 m25Var = (m25) obj;
                if (!z) {
                    m25Var.i(editTextBoldCursor.getText().toString());
                }
                m25Var.m();
                if (m25Var.B != z) {
                    m25Var.B = z;
                    m25Var.m.setPadding(0, 0, z ? nm.M(28.0f) : 0, 0);
                    m25Var.o.animate().cancel();
                    ImageView imageView = m25Var.o;
                    if (z) {
                        imageView.setVisibility(0);
                        m25Var.o.setAlpha(0.0f);
                        m25Var.o.setScaleX(0.6f);
                        m25Var.o.setScaleY(0.6f);
                        m25Var.o.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(h63.h).withEndAction(null).start();
                    } else {
                        imageView.animate().alpha(0.0f).scaleX(0.6f).scaleY(0.6f).setDuration(160L).setInterpolator(h63.h).withEndAction(new c25(m25Var, b2)).start();
                    }
                }
                m25Var.l();
                break;
            default:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                passcodeActivity.w.setEditText((hm2) editTextBoldCursor);
                passcodeActivity.w.setDispatchBackWhenEmpty(true);
                break;
        }
    }
}
