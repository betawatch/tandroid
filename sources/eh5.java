// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class eh5 implements TextWatcher {
    public final /* synthetic */ fh5 a;

    public eh5(fh5 fh5Var) {
        this.a = fh5Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        String trim = editable.toString().trim();
        fh5 fh5Var = this.a;
        ih5 ih5Var = fh5Var.h;
        if (fh5Var.c != 0) {
            ih5Var.getConnectionsManager().cancelRequest(fh5Var.c, true);
            fh5Var.c = 0;
        }
        ji4 ji4Var = fh5Var.d;
        if (ji4Var != null) {
            pl.r(ji4Var);
        }
        fh5Var.e = null;
        if (trim.isEmpty()) {
            ih5Var.i0(null);
            return;
        }
        ji4 ji4Var2 = new ji4(this, trim, (byte) 27);
        fh5Var.d = ji4Var2;
        pl.f3(ji4Var2, 300L);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
