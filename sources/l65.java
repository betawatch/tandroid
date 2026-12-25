// default package

import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class l65 implements View.OnFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ EditTextBoldCursor c;

    public /* synthetic */ l65(Object obj, EditTextBoldCursor editTextBoldCursor, byte b) {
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
                q65 q65Var = (q65) obj;
                if (!z) {
                    q65Var.i(editTextBoldCursor.getText().toString());
                }
                q65Var.m();
                if (q65Var.B != z) {
                    q65Var.B = z;
                    q65Var.m.setPadding(0, 0, z ? cn.M(28.0f) : 0, 0);
                    q65Var.o.animate().cancel();
                    ImageView imageView = q65Var.o;
                    if (z) {
                        imageView.setVisibility(0);
                        q65Var.o.setAlpha(0.0f);
                        q65Var.o.setScaleX(0.6f);
                        q65Var.o.setScaleY(0.6f);
                        q65Var.o.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(k93.h).withEndAction(null).start();
                    } else {
                        imageView.animate().alpha(0.0f).scaleX(0.6f).scaleY(0.6f).setDuration(160L).setInterpolator(k93.h).withEndAction(new h65(q65Var, b2)).start();
                    }
                }
                q65Var.l();
                break;
            default:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                passcodeActivity.w.setEditText((cp2) editTextBoldCursor);
                passcodeActivity.w.setDispatchBackWhenEmpty(true);
                break;
        }
    }
}
