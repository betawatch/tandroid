// default package

import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o65 implements View.OnFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ EditTextBoldCursor c;

    public /* synthetic */ o65(Object obj, EditTextBoldCursor editTextBoldCursor, byte b) {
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
                t65 t65Var = (t65) obj;
                if (!z) {
                    t65Var.i(editTextBoldCursor.getText().toString());
                }
                t65Var.m();
                if (t65Var.B != z) {
                    t65Var.B = z;
                    t65Var.m.setPadding(0, 0, z ? cn.M(28.0f) : 0, 0);
                    t65Var.o.animate().cancel();
                    ImageView imageView = t65Var.o;
                    if (z) {
                        imageView.setVisibility(0);
                        t65Var.o.setAlpha(0.0f);
                        t65Var.o.setScaleX(0.6f);
                        t65Var.o.setScaleY(0.6f);
                        t65Var.o.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(m93.h).withEndAction(null).start();
                    } else {
                        imageView.animate().alpha(0.0f).scaleX(0.6f).scaleY(0.6f).setDuration(160L).setInterpolator(m93.h).withEndAction(new k65(t65Var, b2)).start();
                    }
                }
                t65Var.l();
                break;
            default:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                passcodeActivity.w.setEditText((ep2) editTextBoldCursor);
                passcodeActivity.w.setDispatchBackWhenEmpty(true);
                break;
        }
    }
}
