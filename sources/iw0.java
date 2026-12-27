// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iw0 implements View.OnFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y98 b;
    public final /* synthetic */ EditTextBoldCursor c;

    public /* synthetic */ iw0(y98 y98Var, EditTextBoldCursor editTextBoldCursor, byte b) {
        this.a = b;
        this.b = y98Var;
        this.c = editTextBoldCursor;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        byte b = this.a;
        EditTextBoldCursor editTextBoldCursor = this.c;
        y98 y98Var = this.b;
        switch (b) {
            case 0:
                y98Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                break;
            case 1:
                y98Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                break;
            default:
                y98Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                break;
        }
    }
}
