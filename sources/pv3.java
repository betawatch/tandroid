// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class pv3 implements TextWatcher {
    public final /* synthetic */ int a;
    public final /* synthetic */ aw3 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ rv3 d;

    public pv3(rv3 rv3Var, int i, aw3 aw3Var, boolean z) {
        this.d = rv3Var;
        this.a = i;
        this.b = aw3Var;
        this.c = z;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        rv3 rv3Var = this.d;
        boolean z = rv3Var.a;
        int i = this.a;
        if (!z) {
            if (i > 0 && editable != null && editable.length() > i) {
                rv3Var.a = true;
                CharSequence subSequence = editable.subSequence(0, i);
                aw3 aw3Var = this.b;
                aw3Var.setText(subSequence);
                aw3Var.setSelection(aw3Var.length());
                rv3Var.a = false;
            }
            rv3Var.b(editable);
        }
        if (this.c) {
            while (true) {
                int indexOf = editable.toString().indexOf("\n");
                if (indexOf < 0) {
                    break;
                } else {
                    editable.delete(indexOf, indexOf + 1);
                }
            }
        }
        un unVar = rv3Var.y;
        if (unVar == null || i <= 0) {
            return;
        }
        unVar.a();
        rv3Var.c();
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
