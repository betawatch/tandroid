// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q3b implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ iic c;
    public final /* synthetic */ a61 d;
    public final /* synthetic */ EditTextBoldCursor e;
    public final /* synthetic */ ky0[] f;

    public /* synthetic */ q3b(boolean[] zArr, iic iicVar, a61 a61Var, EditTextBoldCursor editTextBoldCursor, ky0[] ky0VarArr) {
        this.b = zArr;
        this.c = iicVar;
        this.d = a61Var;
        this.e = editTextBoldCursor;
        this.f = ky0VarArr;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ky0[] ky0VarArr = this.f;
        EditTextBoldCursor editTextBoldCursor = this.e;
        a61 a61Var = this.d;
        iic iicVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    String obj = editTextBoldCursor.getText().toString();
                    zArr[0] = true;
                    a61Var.setLoading(true);
                    iicVar.a(Long.valueOf(TextUtils.isEmpty(obj) ? 0L : Long.parseLong(obj)), new s3b(editTextBoldCursor, ky0VarArr, (byte) 2));
                    break;
                }
                break;
            default:
                if (!zArr[0]) {
                    zArr[0] = true;
                    a61Var.setLoading(true);
                    iicVar.a(0L, new iya(zArr, editTextBoldCursor, ky0VarArr, (byte) 7));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ q3b(boolean[] zArr, iic iicVar, EditTextBoldCursor editTextBoldCursor, a61 a61Var, ky0[] ky0VarArr) {
        this.b = zArr;
        this.c = iicVar;
        this.e = editTextBoldCursor;
        this.d = a61Var;
        this.f = ky0VarArr;
    }
}
