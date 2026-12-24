// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nw0 implements View.OnFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ab8 b;
    public final /* synthetic */ EditTextBoldCursor c;

    public /* synthetic */ nw0(ab8 ab8Var, EditTextBoldCursor editTextBoldCursor, byte b) {
        this.a = b;
        this.b = ab8Var;
        this.c = editTextBoldCursor;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        byte b = this.a;
        EditTextBoldCursor editTextBoldCursor = this.c;
        ab8 ab8Var = this.b;
        switch (b) {
            case 0:
                ab8Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                break;
            case 1:
                ab8Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                break;
            default:
                ab8Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                break;
        }
    }
}
