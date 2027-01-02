// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class uu0 implements View.OnFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wx7 b;
    public final /* synthetic */ EditTextBoldCursor c;

    public /* synthetic */ uu0(wx7 wx7Var, EditTextBoldCursor editTextBoldCursor, byte b) {
        this.a = b;
        this.b = wx7Var;
        this.c = editTextBoldCursor;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        byte b = this.a;
        EditTextBoldCursor editTextBoldCursor = this.c;
        wx7 wx7Var = this.b;
        switch (b) {
            case 0:
                wx7Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                break;
            case 1:
                wx7Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                break;
            default:
                wx7Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                break;
        }
    }
}
