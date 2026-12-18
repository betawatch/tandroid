// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ov0 implements View.OnFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l98 b;
    public final /* synthetic */ EditTextBoldCursor c;

    public /* synthetic */ ov0(l98 l98Var, EditTextBoldCursor editTextBoldCursor, byte b) {
        this.a = b;
        this.b = l98Var;
        this.c = editTextBoldCursor;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        byte b = this.a;
        EditTextBoldCursor editTextBoldCursor = this.c;
        l98 l98Var = this.b;
        switch (b) {
            case 0:
                l98Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                break;
            case 1:
                l98Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                break;
            default:
                l98Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                break;
        }
    }
}
