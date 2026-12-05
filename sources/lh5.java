// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class lh5 implements TextWatcher {
    public final /* synthetic */ mh5 a;

    public lh5(mh5 mh5Var) {
        this.a = mh5Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        String trim = editable.toString().trim();
        mh5 mh5Var = this.a;
        qh5 qh5Var = mh5Var.h;
        if (mh5Var.c != 0) {
            qh5Var.getConnectionsManager().cancelRequest(mh5Var.c, true);
            mh5Var.c = 0;
        }
        vh4 vh4Var = mh5Var.d;
        if (vh4Var != null) {
            pl.r(vh4Var);
        }
        mh5Var.e = null;
        if (trim.isEmpty()) {
            qh5Var.i0(null);
            return;
        }
        vh4 vh4Var2 = new vh4(this, trim, (byte) 29);
        mh5Var.d = vh4Var2;
        pl.f3(vh4Var2, 300L);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
