// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t1b implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ ggc c;
    public final /* synthetic */ d51 d;
    public final /* synthetic */ EditTextBoldCursor e;
    public final /* synthetic */ nx0[] f;

    public /* synthetic */ t1b(boolean[] zArr, ggc ggcVar, d51 d51Var, EditTextBoldCursor editTextBoldCursor, nx0[] nx0VarArr) {
        this.b = zArr;
        this.c = ggcVar;
        this.d = d51Var;
        this.e = editTextBoldCursor;
        this.f = nx0VarArr;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        nx0[] nx0VarArr = this.f;
        EditTextBoldCursor editTextBoldCursor = this.e;
        d51 d51Var = this.d;
        ggc ggcVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    String obj = editTextBoldCursor.getText().toString();
                    zArr[0] = true;
                    d51Var.setLoading(true);
                    ggcVar.a(Long.valueOf(TextUtils.isEmpty(obj) ? 0L : Long.parseLong(obj)), new v1b(editTextBoldCursor, nx0VarArr, (byte) 2));
                    break;
                }
                break;
            default:
                if (!zArr[0]) {
                    zArr[0] = true;
                    d51Var.setLoading(true);
                    ggcVar.a(0L, new lwa(zArr, editTextBoldCursor, nx0VarArr, (byte) 7));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ t1b(boolean[] zArr, ggc ggcVar, EditTextBoldCursor editTextBoldCursor, d51 d51Var, nx0[] nx0VarArr) {
        this.b = zArr;
        this.c = ggcVar;
        this.e = editTextBoldCursor;
        this.d = d51Var;
        this.f = nx0VarArr;
    }
}
