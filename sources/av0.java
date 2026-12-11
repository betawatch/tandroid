// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class av0 implements View.OnFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r18 b;
    public final /* synthetic */ EditTextBoldCursor c;

    public /* synthetic */ av0(r18 r18Var, EditTextBoldCursor editTextBoldCursor, byte b) {
        this.a = b;
        this.b = r18Var;
        this.c = editTextBoldCursor;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        byte b = this.a;
        EditTextBoldCursor editTextBoldCursor = this.c;
        r18 r18Var = this.b;
        switch (b) {
            case 0:
                r18Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                break;
            case 1:
                r18Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                break;
            default:
                r18Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                break;
        }
    }
}
