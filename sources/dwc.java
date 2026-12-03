// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class dwc implements TextWatcher {
    public final /* synthetic */ String[] a;
    public final /* synthetic */ jmc b;
    public final /* synthetic */ Runnable[] c;
    public final /* synthetic */ yk0 d;

    public dwc(String[] strArr, jmc jmcVar, Runnable[] runnableArr, yk0 yk0Var) {
        this.a = strArr;
        this.b = jmcVar;
        this.c = runnableArr;
        this.d = yk0Var;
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
        yk0 yk0Var = this.d;
        pl.r(yk0Var);
        pl.f3(yk0Var, 1000L);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
