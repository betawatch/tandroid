// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iw0 implements View.OnFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wa8 b;
    public final /* synthetic */ EditTextBoldCursor c;

    public /* synthetic */ iw0(wa8 wa8Var, EditTextBoldCursor editTextBoldCursor, byte b) {
        this.a = b;
        this.b = wa8Var;
        this.c = editTextBoldCursor;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        byte b = this.a;
        EditTextBoldCursor editTextBoldCursor = this.c;
        wa8 wa8Var = this.b;
        switch (b) {
            case 0:
                wa8Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                break;
            case 1:
                wa8Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                break;
            default:
                wa8Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                break;
        }
    }
}
