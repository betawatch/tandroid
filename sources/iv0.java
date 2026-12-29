// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class iv0 implements View.OnFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w48 b;
    public final /* synthetic */ EditTextBoldCursor c;

    public /* synthetic */ iv0(w48 w48Var, EditTextBoldCursor editTextBoldCursor, byte b) {
        this.a = b;
        this.b = w48Var;
        this.c = editTextBoldCursor;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        byte b = this.a;
        EditTextBoldCursor editTextBoldCursor = this.c;
        w48 w48Var = this.b;
        switch (b) {
            case 0:
                w48Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                break;
            case 1:
                w48Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                break;
            default:
                w48Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                break;
        }
    }
}
