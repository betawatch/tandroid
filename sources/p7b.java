// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p7b implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ jmc c;
    public final /* synthetic */ o61 d;
    public final /* synthetic */ EditTextBoldCursor e;
    public final /* synthetic */ vy0[] f;

    public /* synthetic */ p7b(boolean[] zArr, jmc jmcVar, o61 o61Var, EditTextBoldCursor editTextBoldCursor, vy0[] vy0VarArr) {
        this.b = zArr;
        this.c = jmcVar;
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
        jmc jmcVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    String obj = editTextBoldCursor.getText().toString();
                    zArr[0] = true;
                    o61Var.setLoading(true);
                    jmcVar.a(Long.valueOf(TextUtils.isEmpty(obj) ? 0L : Long.parseLong(obj)), new r7b(editTextBoldCursor, vy0VarArr, (byte) 2));
                    break;
                }
                break;
            default:
                if (!zArr[0]) {
                    zArr[0] = true;
                    o61Var.setLoading(true);
                    jmcVar.a(0L, new gza(zArr, editTextBoldCursor, vy0VarArr, (byte) 12));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ p7b(boolean[] zArr, jmc jmcVar, EditTextBoldCursor editTextBoldCursor, o61 o61Var, vy0[] vy0VarArr) {
        this.b = zArr;
        this.c = jmcVar;
        this.e = editTextBoldCursor;
        this.d = o61Var;
        this.f = vy0VarArr;
    }
}
