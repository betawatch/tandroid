// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class euc implements TextWatcher {
    public final /* synthetic */ String[] a;
    public final /* synthetic */ nnc b;
    public final /* synthetic */ Runnable[] c;
    public final /* synthetic */ l84 d;

    public euc(String[] strArr, nnc nncVar, Runnable[] runnableArr, l84 l84Var) {
        this.a = strArr;
        this.b = nncVar;
        this.c = runnableArr;
        this.d = l84Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        this.a[0] = editable.toString();
        this.b.run();
        Runnable[] runnableArr = this.c;
        Runnable runnable = runnableArr[0];
        if (runnable != null) {
            runnable.run();
            runnableArr[0] = null;
        }
        l84 l84Var = this.d;
        hl.r(l84Var);
        hl.e3(l84Var, 1000L);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
