// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class mw0 implements View.OnFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ da8 b;
    public final /* synthetic */ EditTextBoldCursor c;

    public /* synthetic */ mw0(da8 da8Var, EditTextBoldCursor editTextBoldCursor, byte b) {
        this.a = b;
        this.b = da8Var;
        this.c = editTextBoldCursor;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        byte b = this.a;
        EditTextBoldCursor editTextBoldCursor = this.c;
        da8 da8Var = this.b;
        switch (b) {
            case 0:
                da8Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                break;
            case 1:
                da8Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                break;
            default:
                da8Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                break;
        }
    }
}
