// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class av0 implements View.OnFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x28 b;
    public final /* synthetic */ EditTextBoldCursor c;

    public /* synthetic */ av0(x28 x28Var, EditTextBoldCursor editTextBoldCursor, byte b) {
        this.a = b;
        this.b = x28Var;
        this.c = editTextBoldCursor;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        byte b = this.a;
        EditTextBoldCursor editTextBoldCursor = this.c;
        x28 x28Var = this.b;
        switch (b) {
            case 0:
                x28Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                break;
            case 1:
                x28Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                break;
            default:
                x28Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                break;
        }
    }
}
