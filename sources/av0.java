// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class av0 implements View.OnFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c28 b;
    public final /* synthetic */ EditTextBoldCursor c;

    public /* synthetic */ av0(c28 c28Var, EditTextBoldCursor editTextBoldCursor, byte b) {
        this.a = b;
        this.b = c28Var;
        this.c = editTextBoldCursor;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        byte b = this.a;
        EditTextBoldCursor editTextBoldCursor = this.c;
        c28 c28Var = this.b;
        switch (b) {
            case 0:
                c28Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                break;
            case 1:
                c28Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                break;
            default:
                c28Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                break;
        }
    }
}
