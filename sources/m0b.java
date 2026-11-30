// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m0b implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ zec c;
    public final /* synthetic */ d51 d;
    public final /* synthetic */ EditTextBoldCursor e;
    public final /* synthetic */ nx0[] f;

    public /* synthetic */ m0b(boolean[] zArr, zec zecVar, d51 d51Var, EditTextBoldCursor editTextBoldCursor, nx0[] nx0VarArr) {
        this.b = zArr;
        this.c = zecVar;
        this.d = d51Var;
        this.e = editTextBoldCursor;
        this.f = nx0VarArr;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        nx0[] nx0VarArr = this.f;
        EditTextBoldCursor editTextBoldCursor = this.e;
        d51 d51Var = this.d;
        zec zecVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    String obj = editTextBoldCursor.getText().toString();
                    zArr[0] = true;
                    d51Var.setLoading(true);
                    zecVar.a(Long.valueOf(TextUtils.isEmpty(obj) ? 0L : Long.parseLong(obj)), new o0b(editTextBoldCursor, nx0VarArr, (byte) 2));
                    break;
                }
                break;
            default:
                if (!zArr[0]) {
                    zArr[0] = true;
                    d51Var.setLoading(true);
                    zecVar.a(0L, new dva(zArr, editTextBoldCursor, nx0VarArr, (byte) 7));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ m0b(boolean[] zArr, zec zecVar, EditTextBoldCursor editTextBoldCursor, d51 d51Var, nx0[] nx0VarArr) {
        this.b = zArr;
        this.c = zecVar;
        this.e = editTextBoldCursor;
        this.d = d51Var;
        this.f = nx0VarArr;
    }
}
