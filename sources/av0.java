// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class av0 implements View.OnFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b38 b;
    public final /* synthetic */ EditTextBoldCursor c;

    public /* synthetic */ av0(b38 b38Var, EditTextBoldCursor editTextBoldCursor, byte b) {
        this.a = b;
        this.b = b38Var;
        this.c = editTextBoldCursor;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        byte b = this.a;
        EditTextBoldCursor editTextBoldCursor = this.c;
        b38 b38Var = this.b;
        switch (b) {
            case 0:
                b38Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                break;
            case 1:
                b38Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                break;
            default:
                b38Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                break;
        }
    }
}
