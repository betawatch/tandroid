// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class kw3 implements TextWatcher {
    public final /* synthetic */ int a;
    public final /* synthetic */ vw3 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ mw3 d;

    public kw3(mw3 mw3Var, int i, vw3 vw3Var, boolean z) {
        this.d = mw3Var;
        this.a = i;
        this.b = vw3Var;
        this.c = z;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        mw3 mw3Var = this.d;
        boolean z = mw3Var.a;
        int i = this.a;
        if (!z) {
            if (i > 0 && editable != null && editable.length() > i) {
                mw3Var.a = true;
                CharSequence subSequence = editable.subSequence(0, i);
                vw3 vw3Var = this.b;
                vw3Var.setText(subSequence);
                vw3Var.setSelection(vw3Var.length());
                mw3Var.a = false;
            }
            mw3Var.b(editable);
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
        io ioVar = mw3Var.y;
        if (ioVar == null || i <= 0) {
            return;
        }
        ioVar.a();
        mw3Var.c();
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
