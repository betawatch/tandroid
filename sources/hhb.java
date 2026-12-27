// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hhb implements View.OnClickListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ jhe c;
    public final /* synthetic */ z71 d;
    public final /* synthetic */ EditTextBoldCursor e;
    public final /* synthetic */ d01[] f;

    public /* synthetic */ hhb(boolean[] zArr, jhe jheVar, z71 z71Var, EditTextBoldCursor editTextBoldCursor, d01[] d01VarArr) {
        this.b = zArr;
        this.c = jheVar;
        this.d = z71Var;
        this.e = editTextBoldCursor;
        this.f = d01VarArr;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        d01[] d01VarArr = this.f;
        EditTextBoldCursor editTextBoldCursor = this.e;
        z71 z71Var = this.d;
        jhe jheVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    String obj = editTextBoldCursor.getText().toString();
                    zArr[0] = true;
                    z71Var.setLoading(true);
                    jheVar.a(Long.valueOf(TextUtils.isEmpty(obj) ? 0L : Long.parseLong(obj)), new jhb(editTextBoldCursor, d01VarArr, (byte) 2));
                    break;
                }
                break;
            default:
                if (!zArr[0]) {
                    zArr[0] = true;
                    z71Var.setLoading(true);
                    jheVar.a(0L, new kta(zArr, editTextBoldCursor, d01VarArr, (byte) 22));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ hhb(boolean[] zArr, jhe jheVar, EditTextBoldCursor editTextBoldCursor, z71 z71Var, d01[] d01VarArr) {
        this.b = zArr;
        this.c = jheVar;
        this.e = editTextBoldCursor;
        this.d = z71Var;
        this.f = d01VarArr;
    }
}
