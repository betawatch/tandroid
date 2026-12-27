// default package

import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i65 implements View.OnFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ EditTextBoldCursor c;

    public /* synthetic */ i65(Object obj, EditTextBoldCursor editTextBoldCursor, byte b) {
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
                n65 n65Var = (n65) obj;
                if (!z) {
                    n65Var.i(editTextBoldCursor.getText().toString());
                }
                n65Var.m();
                if (n65Var.B != z) {
                    n65Var.B = z;
                    n65Var.m.setPadding(0, 0, z ? an.M(28.0f) : 0, 0);
                    n65Var.o.animate().cancel();
                    ImageView imageView = n65Var.o;
                    if (z) {
                        imageView.setVisibility(0);
                        n65Var.o.setAlpha(0.0f);
                        n65Var.o.setScaleX(0.6f);
                        n65Var.o.setScaleY(0.6f);
                        n65Var.o.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(d93.h).withEndAction(null).start();
                    } else {
                        imageView.animate().alpha(0.0f).scaleX(0.6f).scaleY(0.6f).setDuration(160L).setInterpolator(d93.h).withEndAction(new e65(n65Var, b2)).start();
                    }
                }
                n65Var.l();
                break;
            default:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                passcodeActivity.w.setEditText((wo2) editTextBoldCursor);
                passcodeActivity.w.setDispatchBackWhenEmpty(true);
                break;
        }
    }
}
