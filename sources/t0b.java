// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t0b implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ kfc c;
    public final /* synthetic */ c61 d;
    public final /* synthetic */ EditTextBoldCursor e;
    public final /* synthetic */ my0[] f;

    public /* synthetic */ t0b(boolean[] zArr, kfc kfcVar, c61 c61Var, EditTextBoldCursor editTextBoldCursor, my0[] my0VarArr) {
        this.b = zArr;
        this.c = kfcVar;
        this.d = c61Var;
        this.e = editTextBoldCursor;
        this.f = my0VarArr;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        my0[] my0VarArr = this.f;
        EditTextBoldCursor editTextBoldCursor = this.e;
        c61 c61Var = this.d;
        kfc kfcVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    String obj = editTextBoldCursor.getText().toString();
                    zArr[0] = true;
                    c61Var.setLoading(true);
                    kfcVar.a(Long.valueOf(TextUtils.isEmpty(obj) ? 0L : Long.parseLong(obj)), new v0b(editTextBoldCursor, my0VarArr, (byte) 2));
                    break;
                }
                break;
            default:
                if (!zArr[0]) {
                    zArr[0] = true;
                    c61Var.setLoading(true);
                    kfcVar.a(0L, new kza(zArr, editTextBoldCursor, my0VarArr, (byte) 1));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ t0b(boolean[] zArr, kfc kfcVar, EditTextBoldCursor editTextBoldCursor, c61 c61Var, my0[] my0VarArr) {
        this.b = zArr;
        this.c = kfcVar;
        this.e = editTextBoldCursor;
        this.d = c61Var;
        this.f = my0VarArr;
    }
}
