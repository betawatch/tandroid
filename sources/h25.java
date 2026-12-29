// default package

import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class h25 implements View.OnFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ EditTextBoldCursor c;

    public /* synthetic */ h25(Object obj, EditTextBoldCursor editTextBoldCursor, byte b) {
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
                n25 n25Var = (n25) obj;
                if (!z) {
                    n25Var.i(editTextBoldCursor.getText().toString());
                }
                n25Var.m();
                if (n25Var.B != z) {
                    n25Var.B = z;
                    n25Var.m.setPadding(0, 0, z ? nm.M(28.0f) : 0, 0);
                    n25Var.o.animate().cancel();
                    ImageView imageView = n25Var.o;
                    if (z) {
                        imageView.setVisibility(0);
                        n25Var.o.setAlpha(0.0f);
                        n25Var.o.setScaleX(0.6f);
                        n25Var.o.setScaleY(0.6f);
                        n25Var.o.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(i63.h).withEndAction(null).start();
                    } else {
                        imageView.animate().alpha(0.0f).scaleX(0.6f).scaleY(0.6f).setDuration(160L).setInterpolator(i63.h).withEndAction(new d25(n25Var, b2)).start();
                    }
                }
                n25Var.l();
                break;
            default:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                passcodeActivity.w.setEditText((im2) editTextBoldCursor);
                passcodeActivity.w.setDispatchBackWhenEmpty(true);
                break;
        }
    }
}
