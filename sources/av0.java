// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class av0 implements View.OnFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y28 b;
    public final /* synthetic */ EditTextBoldCursor c;

    public /* synthetic */ av0(y28 y28Var, EditTextBoldCursor editTextBoldCursor, byte b) {
        this.a = b;
        this.b = y28Var;
        this.c = editTextBoldCursor;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        byte b = this.a;
        EditTextBoldCursor editTextBoldCursor = this.c;
        y28 y28Var = this.b;
        switch (b) {
            case 0:
                y28Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                break;
            case 1:
                y28Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                break;
            default:
                y28Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                break;
        }
    }
}
