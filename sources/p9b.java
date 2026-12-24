// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class p9b implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ vpc c;
    public final /* synthetic */ l61 d;
    public final /* synthetic */ EditTextBoldCursor e;
    public final /* synthetic */ ry0[] f;

    public /* synthetic */ p9b(boolean[] zArr, vpc vpcVar, l61 l61Var, EditTextBoldCursor editTextBoldCursor, ry0[] ry0VarArr) {
        this.b = zArr;
        this.c = vpcVar;
        this.d = l61Var;
        this.e = editTextBoldCursor;
        this.f = ry0VarArr;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ry0[] ry0VarArr = this.f;
        EditTextBoldCursor editTextBoldCursor = this.e;
        l61 l61Var = this.d;
        vpc vpcVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    String obj = editTextBoldCursor.getText().toString();
                    zArr[0] = true;
                    l61Var.setLoading(true);
                    vpcVar.a(Long.valueOf(TextUtils.isEmpty(obj) ? 0L : Long.parseLong(obj)), new r9b(editTextBoldCursor, ry0VarArr, (byte) 2));
                    break;
                }
                break;
            default:
                if (!zArr[0]) {
                    zArr[0] = true;
                    l61Var.setLoading(true);
                    vpcVar.a(0L, new dra(zArr, editTextBoldCursor, ry0VarArr, (byte) 20));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ p9b(boolean[] zArr, vpc vpcVar, EditTextBoldCursor editTextBoldCursor, l61 l61Var, ry0[] ry0VarArr) {
        this.b = zArr;
        this.c = vpcVar;
        this.e = editTextBoldCursor;
        this.d = l61Var;
        this.f = ry0VarArr;
    }
}
