// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class tyc implements TextWatcher {
    public final /* synthetic */ String[] a;
    public final /* synthetic */ gwc b;
    public final /* synthetic */ Runnable[] c;
    public final /* synthetic */ jl0 d;

    public tyc(String[] strArr, gwc gwcVar, Runnable[] runnableArr, jl0 jl0Var) {
        this.a = strArr;
        this.b = gwcVar;
        this.c = runnableArr;
        this.d = jl0Var;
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
        jl0 jl0Var = this.d;
        bm.r(jl0Var);
        bm.g3(jl0Var, 1000L);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
