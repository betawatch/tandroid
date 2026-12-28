// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class d6b implements View.OnClickListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ w7f c;
    public final /* synthetic */ v61 d;
    public final /* synthetic */ EditTextBoldCursor e;
    public final /* synthetic */ dz0[] f;

    public /* synthetic */ d6b(boolean[] zArr, w7f w7fVar, v61 v61Var, EditTextBoldCursor editTextBoldCursor, dz0[] dz0VarArr) {
        this.b = zArr;
        this.c = w7fVar;
        this.d = v61Var;
        this.e = editTextBoldCursor;
        this.f = dz0VarArr;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        dz0[] dz0VarArr = this.f;
        EditTextBoldCursor editTextBoldCursor = this.e;
        v61 v61Var = this.d;
        w7f w7fVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    String obj = editTextBoldCursor.getText().toString();
                    zArr[0] = true;
                    v61Var.setLoading(true);
                    w7fVar.a(Long.valueOf(TextUtils.isEmpty(obj) ? 0L : Long.parseLong(obj)), new f6b(editTextBoldCursor, dz0VarArr, (byte) 2));
                    break;
                }
                break;
            default:
                if (!zArr[0]) {
                    zArr[0] = true;
                    v61Var.setLoading(true);
                    w7fVar.a(0L, new xna(zArr, editTextBoldCursor, dz0VarArr, (byte) 21));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ d6b(boolean[] zArr, w7f w7fVar, EditTextBoldCursor editTextBoldCursor, v61 v61Var, dz0[] dz0VarArr) {
        this.b = zArr;
        this.c = w7fVar;
        this.e = editTextBoldCursor;
        this.d = v61Var;
        this.f = dz0VarArr;
    }
}
