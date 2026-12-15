// default package

import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g15 implements View.OnFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ EditTextBoldCursor c;

    public /* synthetic */ g15(Object obj, EditTextBoldCursor editTextBoldCursor, byte b) {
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
                l15 l15Var = (l15) obj;
                if (!z) {
                    l15Var.i(editTextBoldCursor.getText().toString());
                }
                l15Var.m();
                if (l15Var.B != z) {
                    l15Var.B = z;
                    l15Var.m.setPadding(0, 0, z ? bm.M(28.0f) : 0, 0);
                    l15Var.o.animate().cancel();
                    ImageView imageView = l15Var.o;
                    if (z) {
                        imageView.setVisibility(0);
                        l15Var.o.setAlpha(0.0f);
                        l15Var.o.setScaleX(0.6f);
                        l15Var.o.setScaleY(0.6f);
                        l15Var.o.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(f73.h).withEndAction(null).start();
                    } else {
                        imageView.animate().alpha(0.0f).scaleX(0.6f).scaleY(0.6f).setDuration(160L).setInterpolator(f73.h).withEndAction(new c15(l15Var, b2)).start();
                    }
                }
                l15Var.l();
                break;
            default:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                passcodeActivity.w.setEditText((zm2) editTextBoldCursor);
                passcodeActivity.w.setDispatchBackWhenEmpty(true);
                break;
        }
    }
}
