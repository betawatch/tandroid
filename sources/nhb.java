// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class nhb implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ dyc c;
    public final /* synthetic */ f81 d;
    public final /* synthetic */ EditTextBoldCursor e;
    public final /* synthetic */ i01[] f;

    public /* synthetic */ nhb(boolean[] zArr, dyc dycVar, f81 f81Var, EditTextBoldCursor editTextBoldCursor, i01[] i01VarArr) {
        this.b = zArr;
        this.c = dycVar;
        this.d = f81Var;
        this.e = editTextBoldCursor;
        this.f = i01VarArr;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        i01[] i01VarArr = this.f;
        EditTextBoldCursor editTextBoldCursor = this.e;
        f81 f81Var = this.d;
        dyc dycVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    String obj = editTextBoldCursor.getText().toString();
                    zArr[0] = true;
                    f81Var.setLoading(true);
                    dycVar.a(Long.valueOf(TextUtils.isEmpty(obj) ? 0L : Long.parseLong(obj)), new phb(editTextBoldCursor, i01VarArr, (byte) 2));
                    break;
                }
                break;
            default:
                if (!zArr[0]) {
                    zArr[0] = true;
                    f81Var.setLoading(true);
                    dycVar.a(0L, new sta(zArr, editTextBoldCursor, i01VarArr, (byte) 22));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ nhb(boolean[] zArr, dyc dycVar, EditTextBoldCursor editTextBoldCursor, f81 f81Var, i01[] i01VarArr) {
        this.b = zArr;
        this.c = dycVar;
        this.e = editTextBoldCursor;
        this.d = f81Var;
        this.f = i01VarArr;
    }
}
