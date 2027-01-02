// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class cwa implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ qjf c;
    public final /* synthetic */ e61 d;
    public final /* synthetic */ EditTextBoldCursor e;
    public final /* synthetic */ ny0[] f;

    public /* synthetic */ cwa(boolean[] zArr, qjf qjfVar, e61 e61Var, EditTextBoldCursor editTextBoldCursor, ny0[] ny0VarArr) {
        this.b = zArr;
        this.c = qjfVar;
        this.d = e61Var;
        this.e = editTextBoldCursor;
        this.f = ny0VarArr;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ny0[] ny0VarArr = this.f;
        EditTextBoldCursor editTextBoldCursor = this.e;
        e61 e61Var = this.d;
        qjf qjfVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    String obj = editTextBoldCursor.getText().toString();
                    zArr[0] = true;
                    e61Var.setLoading(true);
                    qjfVar.a(Long.valueOf(TextUtils.isEmpty(obj) ? 0L : Long.parseLong(obj)), new dwa(editTextBoldCursor, ny0VarArr, (byte) 2));
                    break;
                }
                break;
            default:
                if (!zArr[0]) {
                    zArr[0] = true;
                    e61Var.setLoading(true);
                    qjfVar.a(0L, new y9a(zArr, editTextBoldCursor, ny0VarArr, (byte) 23));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ cwa(boolean[] zArr, qjf qjfVar, EditTextBoldCursor editTextBoldCursor, e61 e61Var, ny0[] ny0VarArr) {
        this.b = zArr;
        this.c = qjfVar;
        this.e = editTextBoldCursor;
        this.d = e61Var;
        this.f = ny0VarArr;
    }
}
