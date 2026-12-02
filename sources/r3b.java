// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r3b implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ jic c;
    public final /* synthetic */ a61 d;
    public final /* synthetic */ EditTextBoldCursor e;
    public final /* synthetic */ ky0[] f;

    public /* synthetic */ r3b(boolean[] zArr, jic jicVar, a61 a61Var, EditTextBoldCursor editTextBoldCursor, ky0[] ky0VarArr) {
        this.b = zArr;
        this.c = jicVar;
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
        jic jicVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    String obj = editTextBoldCursor.getText().toString();
                    zArr[0] = true;
                    a61Var.setLoading(true);
                    jicVar.a(Long.valueOf(TextUtils.isEmpty(obj) ? 0L : Long.parseLong(obj)), new t3b(editTextBoldCursor, ky0VarArr, (byte) 2));
                    break;
                }
                break;
            default:
                if (!zArr[0]) {
                    zArr[0] = true;
                    a61Var.setLoading(true);
                    jicVar.a(0L, new jya(zArr, editTextBoldCursor, ky0VarArr, (byte) 7));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ r3b(boolean[] zArr, jic jicVar, EditTextBoldCursor editTextBoldCursor, a61 a61Var, ky0[] ky0VarArr) {
        this.b = zArr;
        this.c = jicVar;
        this.e = editTextBoldCursor;
        this.d = a61Var;
        this.f = ky0VarArr;
    }
}
