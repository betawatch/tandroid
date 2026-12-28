// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iv0 implements View.OnFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f38 b;
    public final /* synthetic */ EditTextBoldCursor c;

    public /* synthetic */ iv0(f38 f38Var, EditTextBoldCursor editTextBoldCursor, byte b) {
        this.a = b;
        this.b = f38Var;
        this.c = editTextBoldCursor;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        byte b = this.a;
        EditTextBoldCursor editTextBoldCursor = this.c;
        f38 f38Var = this.b;
        switch (b) {
            case 0:
                f38Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                break;
            case 1:
                f38Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                break;
            default:
                f38Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                break;
        }
    }
}
