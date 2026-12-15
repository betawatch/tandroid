// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class p0d implements TextWatcher {
    public final /* synthetic */ String[] a;
    public final /* synthetic */ iwc b;
    public final /* synthetic */ Runnable[] c;
    public final /* synthetic */ kl0 d;

    public p0d(String[] strArr, iwc iwcVar, Runnable[] runnableArr, kl0 kl0Var) {
        this.a = strArr;
        this.b = iwcVar;
        this.c = runnableArr;
        this.d = kl0Var;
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
        kl0 kl0Var = this.d;
        bm.r(kl0Var);
        bm.g3(kl0Var, 1000L);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
