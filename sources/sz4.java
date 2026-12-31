// default package

import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class sz4 implements View.OnFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ EditTextBoldCursor c;

    public /* synthetic */ sz4(Object obj, EditTextBoldCursor editTextBoldCursor, byte b) {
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
                xz4 xz4Var = (xz4) obj;
                if (!z) {
                    xz4Var.i(editTextBoldCursor.getText().toString());
                }
                xz4Var.m();
                if (xz4Var.B != z) {
                    xz4Var.B = z;
                    xz4Var.m.setPadding(0, 0, z ? pm.M(28.0f) : 0, 0);
                    xz4Var.o.animate().cancel();
                    ImageView imageView = xz4Var.o;
                    if (z) {
                        imageView.setVisibility(0);
                        xz4Var.o.setAlpha(0.0f);
                        xz4Var.o.setScaleX(0.6f);
                        xz4Var.o.setScaleY(0.6f);
                        xz4Var.o.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(t43.h).withEndAction(null).start();
                    } else {
                        imageView.animate().alpha(0.0f).scaleX(0.6f).scaleY(0.6f).setDuration(160L).setInterpolator(t43.h).withEndAction(new oz4(xz4Var, b2)).start();
                    }
                }
                xz4Var.l();
                break;
            default:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                passcodeActivity.w.setEditText((vk2) editTextBoldCursor);
                passcodeActivity.w.setDispatchBackWhenEmpty(true);
                break;
        }
    }
}
