// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class d6b implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ qkc c;
    public final /* synthetic */ l61 d;
    public final /* synthetic */ EditTextBoldCursor e;
    public final /* synthetic */ vy0[] f;

    public /* synthetic */ d6b(boolean[] zArr, qkc qkcVar, l61 l61Var, EditTextBoldCursor editTextBoldCursor, vy0[] vy0VarArr) {
        this.b = zArr;
        this.c = qkcVar;
        this.d = l61Var;
        this.e = editTextBoldCursor;
        this.f = vy0VarArr;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        vy0[] vy0VarArr = this.f;
        EditTextBoldCursor editTextBoldCursor = this.e;
        l61 l61Var = this.d;
        qkc qkcVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    String obj = editTextBoldCursor.getText().toString();
                    zArr[0] = true;
                    l61Var.setLoading(true);
                    qkcVar.a(Long.valueOf(TextUtils.isEmpty(obj) ? 0L : Long.parseLong(obj)), new f6b(editTextBoldCursor, vy0VarArr, (byte) 2));
                    break;
                }
                break;
            default:
                if (!zArr[0]) {
                    zArr[0] = true;
                    l61Var.setLoading(true);
                    qkcVar.a(0L, new j0b(zArr, editTextBoldCursor, vy0VarArr, (byte) 10));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ d6b(boolean[] zArr, qkc qkcVar, EditTextBoldCursor editTextBoldCursor, l61 l61Var, vy0[] vy0VarArr) {
        this.b = zArr;
        this.c = qkcVar;
        this.e = editTextBoldCursor;
        this.d = l61Var;
        this.f = vy0VarArr;
    }
}
