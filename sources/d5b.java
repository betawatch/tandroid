// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d5b implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ yjc c;
    public final /* synthetic */ b61 d;
    public final /* synthetic */ EditTextBoldCursor e;
    public final /* synthetic */ ly0[] f;

    public /* synthetic */ d5b(boolean[] zArr, yjc yjcVar, b61 b61Var, EditTextBoldCursor editTextBoldCursor, ly0[] ly0VarArr) {
        this.b = zArr;
        this.c = yjcVar;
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
        yjc yjcVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    String obj = editTextBoldCursor.getText().toString();
                    zArr[0] = true;
                    b61Var.setLoading(true);
                    yjcVar.a(Long.valueOf(TextUtils.isEmpty(obj) ? 0L : Long.parseLong(obj)), new f5b(editTextBoldCursor, ly0VarArr, (byte) 2));
                    break;
                }
                break;
            default:
                if (!zArr[0]) {
                    zArr[0] = true;
                    b61Var.setLoading(true);
                    yjcVar.a(0L, new mza(zArr, editTextBoldCursor, ly0VarArr, (byte) 9));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ d5b(boolean[] zArr, yjc yjcVar, EditTextBoldCursor editTextBoldCursor, b61 b61Var, ly0[] ly0VarArr) {
        this.b = zArr;
        this.c = yjcVar;
        this.e = editTextBoldCursor;
        this.d = b61Var;
        this.f = ly0VarArr;
    }
}
