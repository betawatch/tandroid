// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s7b implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ qmc c;
    public final /* synthetic */ o61 d;
    public final /* synthetic */ EditTextBoldCursor e;
    public final /* synthetic */ vy0[] f;

    public /* synthetic */ s7b(boolean[] zArr, qmc qmcVar, o61 o61Var, EditTextBoldCursor editTextBoldCursor, vy0[] vy0VarArr) {
        this.b = zArr;
        this.c = qmcVar;
        this.d = o61Var;
        this.e = editTextBoldCursor;
        this.f = vy0VarArr;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        vy0[] vy0VarArr = this.f;
        EditTextBoldCursor editTextBoldCursor = this.e;
        o61 o61Var = this.d;
        qmc qmcVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    String obj = editTextBoldCursor.getText().toString();
                    zArr[0] = true;
                    o61Var.setLoading(true);
                    qmcVar.a(Long.valueOf(TextUtils.isEmpty(obj) ? 0L : Long.parseLong(obj)), new u7b(editTextBoldCursor, vy0VarArr, (byte) 2));
                    break;
                }
                break;
            default:
                if (!zArr[0]) {
                    zArr[0] = true;
                    o61Var.setLoading(true);
                    qmcVar.a(0L, new jza(zArr, editTextBoldCursor, vy0VarArr, (byte) 12));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ s7b(boolean[] zArr, qmc qmcVar, EditTextBoldCursor editTextBoldCursor, o61 o61Var, vy0[] vy0VarArr) {
        this.b = zArr;
        this.c = qmcVar;
        this.e = editTextBoldCursor;
        this.d = o61Var;
        this.f = vy0VarArr;
    }
}
