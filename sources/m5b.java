// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class m5b implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ fkc c;
    public final /* synthetic */ g61 d;
    public final /* synthetic */ EditTextBoldCursor e;
    public final /* synthetic */ qy0[] f;

    public /* synthetic */ m5b(boolean[] zArr, fkc fkcVar, g61 g61Var, EditTextBoldCursor editTextBoldCursor, qy0[] qy0VarArr) {
        this.b = zArr;
        this.c = fkcVar;
        this.d = g61Var;
        this.e = editTextBoldCursor;
        this.f = qy0VarArr;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        qy0[] qy0VarArr = this.f;
        EditTextBoldCursor editTextBoldCursor = this.e;
        g61 g61Var = this.d;
        fkc fkcVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    String obj = editTextBoldCursor.getText().toString();
                    zArr[0] = true;
                    g61Var.setLoading(true);
                    fkcVar.a(Long.valueOf(TextUtils.isEmpty(obj) ? 0L : Long.parseLong(obj)), new o5b(editTextBoldCursor, qy0VarArr, (byte) 2));
                    break;
                }
                break;
            default:
                if (!zArr[0]) {
                    zArr[0] = true;
                    g61Var.setLoading(true);
                    fkcVar.a(0L, new vza(zArr, editTextBoldCursor, qy0VarArr, (byte) 9));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ m5b(boolean[] zArr, fkc fkcVar, EditTextBoldCursor editTextBoldCursor, g61 g61Var, qy0[] qy0VarArr) {
        this.b = zArr;
        this.c = fkcVar;
        this.e = editTextBoldCursor;
        this.d = g61Var;
        this.f = qy0VarArr;
    }
}
