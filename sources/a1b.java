// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class a1b implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ rjf c;
    public final /* synthetic */ k61 d;
    public final /* synthetic */ EditTextBoldCursor e;
    public final /* synthetic */ sy0[] f;

    public /* synthetic */ a1b(boolean[] zArr, rjf rjfVar, k61 k61Var, EditTextBoldCursor editTextBoldCursor, sy0[] sy0VarArr) {
        this.b = zArr;
        this.c = rjfVar;
        this.d = k61Var;
        this.e = editTextBoldCursor;
        this.f = sy0VarArr;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        sy0[] sy0VarArr = this.f;
        EditTextBoldCursor editTextBoldCursor = this.e;
        k61 k61Var = this.d;
        rjf rjfVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    String obj = editTextBoldCursor.getText().toString();
                    zArr[0] = true;
                    k61Var.setLoading(true);
                    rjfVar.a(Long.valueOf(TextUtils.isEmpty(obj) ? 0L : Long.parseLong(obj)), new b1b(editTextBoldCursor, sy0VarArr, (byte) 2));
                    break;
                }
                break;
            default:
                if (!zArr[0]) {
                    zArr[0] = true;
                    k61Var.setLoading(true);
                    rjfVar.a(0L, new lea(zArr, editTextBoldCursor, sy0VarArr, (byte) 23));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ a1b(boolean[] zArr, rjf rjfVar, EditTextBoldCursor editTextBoldCursor, k61 k61Var, sy0[] sy0VarArr) {
        this.b = zArr;
        this.c = rjfVar;
        this.e = editTextBoldCursor;
        this.d = k61Var;
        this.f = sy0VarArr;
    }
}
