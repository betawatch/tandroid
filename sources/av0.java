// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class av0 implements View.OnFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t28 b;
    public final /* synthetic */ EditTextBoldCursor c;

    public /* synthetic */ av0(t28 t28Var, EditTextBoldCursor editTextBoldCursor, byte b) {
        this.a = b;
        this.b = t28Var;
        this.c = editTextBoldCursor;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        byte b = this.a;
        EditTextBoldCursor editTextBoldCursor = this.c;
        t28 t28Var = this.b;
        switch (b) {
            case 0:
                t28Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                break;
            case 1:
                t28Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                break;
            default:
                t28Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                break;
        }
    }
}
