// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class pfb implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ rvc c;
    public final /* synthetic */ f71 d;
    public final /* synthetic */ EditTextBoldCursor e;
    public final /* synthetic */ jz0[] f;

    public /* synthetic */ pfb(boolean[] zArr, rvc rvcVar, f71 f71Var, EditTextBoldCursor editTextBoldCursor, jz0[] jz0VarArr) {
        this.b = zArr;
        this.c = rvcVar;
        this.d = f71Var;
        this.e = editTextBoldCursor;
        this.f = jz0VarArr;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        jz0[] jz0VarArr = this.f;
        EditTextBoldCursor editTextBoldCursor = this.e;
        f71 f71Var = this.d;
        rvc rvcVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    String obj = editTextBoldCursor.getText().toString();
                    zArr[0] = true;
                    f71Var.setLoading(true);
                    rvcVar.a(Long.valueOf(TextUtils.isEmpty(obj) ? 0L : Long.parseLong(obj)), new rfb(editTextBoldCursor, jz0VarArr, (byte) 2));
                    break;
                }
                break;
            default:
                if (!zArr[0]) {
                    zArr[0] = true;
                    f71Var.setLoading(true);
                    rvcVar.a(0L, new eza(zArr, editTextBoldCursor, jz0VarArr, (byte) 15));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ pfb(boolean[] zArr, rvc rvcVar, EditTextBoldCursor editTextBoldCursor, f71 f71Var, jz0[] jz0VarArr) {
        this.b = zArr;
        this.c = rvcVar;
        this.e = editTextBoldCursor;
        this.d = f71Var;
        this.f = jz0VarArr;
    }
}
