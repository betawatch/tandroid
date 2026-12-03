// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class cwc implements TextWatcher {
    public final /* synthetic */ String[] a;
    public final /* synthetic */ imc b;
    public final /* synthetic */ Runnable[] c;
    public final /* synthetic */ xk0 d;

    public cwc(String[] strArr, imc imcVar, Runnable[] runnableArr, xk0 xk0Var) {
        this.a = strArr;
        this.b = imcVar;
        this.c = runnableArr;
        this.d = xk0Var;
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
        xk0 xk0Var = this.d;
        ol.r(xk0Var);
        ol.e3(xk0Var, 1000L);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
