// default package

import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l05 implements View.OnFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ EditTextBoldCursor c;

    public /* synthetic */ l05(Object obj, EditTextBoldCursor editTextBoldCursor, byte b) {
        this.a = b;
        this.b = obj;
        this.c = editTextBoldCursor;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        byte b = this.a;
        EditTextBoldCursor editTextBoldCursor = this.c;
        Object obj = this.b;
        switch (b) {
            case 0:
                q05 q05Var = (q05) obj;
                if (!z) {
                    q05Var.i(editTextBoldCursor.getText().toString());
                }
                q05Var.m();
                if (q05Var.B != z) {
                    q05Var.B = z;
                    byte b2 = 0;
                    q05Var.m.setPadding(0, 0, z ? bm.M(28.0f) : 0, 0);
                    q05Var.o.animate().cancel();
                    ImageView imageView = q05Var.o;
                    if (z) {
                        imageView.setVisibility(0);
                        q05Var.o.setAlpha(0.0f);
                        q05Var.o.setScaleX(0.6f);
                        q05Var.o.setScaleY(0.6f);
                        q05Var.o.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(t63.h).withEndAction(null).start();
                    } else {
                        imageView.animate().alpha(0.0f).scaleX(0.6f).scaleY(0.6f).setDuration(160L).setInterpolator(t63.h).withEndAction(new i05(q05Var, b2)).start();
                    }
                }
                q05Var.l();
                break;
            default:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                passcodeActivity.w.setEditText((nm2) editTextBoldCursor);
                passcodeActivity.w.setDispatchBackWhenEmpty(true);
                break;
        }
    }
}
