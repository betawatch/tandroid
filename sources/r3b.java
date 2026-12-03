// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r3b implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ jic c;
    public final /* synthetic */ b61 d;
    public final /* synthetic */ EditTextBoldCursor e;
    public final /* synthetic */ ly0[] f;

    public /* synthetic */ r3b(boolean[] zArr, jic jicVar, b61 b61Var, EditTextBoldCursor editTextBoldCursor, ly0[] ly0VarArr) {
        this.b = zArr;
        this.c = jicVar;
        this.d = b61Var;
        this.e = editTextBoldCursor;
        this.f = ly0VarArr;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ly0[] ly0VarArr = this.f;
        EditTextBoldCursor editTextBoldCursor = this.e;
        b61 b61Var = this.d;
        jic jicVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    String obj = editTextBoldCursor.getText().toString();
                    zArr[0] = true;
                    b61Var.setLoading(true);
                    jicVar.a(Long.valueOf(TextUtils.isEmpty(obj) ? 0L : Long.parseLong(obj)), new t3b(editTextBoldCursor, ly0VarArr, (byte) 2));
                    break;
                }
                break;
            default:
                if (!zArr[0]) {
                    zArr[0] = true;
                    b61Var.setLoading(true);
                    jicVar.a(0L, new jya(zArr, editTextBoldCursor, ly0VarArr, (byte) 7));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ r3b(boolean[] zArr, jic jicVar, EditTextBoldCursor editTextBoldCursor, b61 b61Var, ly0[] ly0VarArr) {
        this.b = zArr;
        this.c = jicVar;
        this.e = editTextBoldCursor;
        this.d = b61Var;
        this.f = ly0VarArr;
    }
}
