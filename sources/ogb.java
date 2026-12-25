// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class ogb implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ vwc c;
    public final /* synthetic */ d81 d;
    public final /* synthetic */ EditTextBoldCursor e;
    public final /* synthetic */ h01[] f;

    public /* synthetic */ ogb(boolean[] zArr, vwc vwcVar, d81 d81Var, EditTextBoldCursor editTextBoldCursor, h01[] h01VarArr) {
        this.b = zArr;
        this.c = vwcVar;
        this.d = d81Var;
        this.e = editTextBoldCursor;
        this.f = h01VarArr;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        h01[] h01VarArr = this.f;
        EditTextBoldCursor editTextBoldCursor = this.e;
        d81 d81Var = this.d;
        vwc vwcVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    String obj = editTextBoldCursor.getText().toString();
                    zArr[0] = true;
                    d81Var.setLoading(true);
                    vwcVar.a(Long.valueOf(TextUtils.isEmpty(obj) ? 0L : Long.parseLong(obj)), new qgb(editTextBoldCursor, h01VarArr, (byte) 2));
                    break;
                }
                break;
            default:
                if (!zArr[0]) {
                    zArr[0] = true;
                    d81Var.setLoading(true);
                    vwcVar.a(0L, new pxa(zArr, editTextBoldCursor, h01VarArr, (byte) 21));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ogb(boolean[] zArr, vwc vwcVar, EditTextBoldCursor editTextBoldCursor, d81 d81Var, h01[] h01VarArr) {
        this.b = zArr;
        this.c = vwcVar;
        this.e = editTextBoldCursor;
        this.d = d81Var;
        this.f = h01VarArr;
    }
}
