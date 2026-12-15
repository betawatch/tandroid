// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class n0d implements TextWatcher {
    public final /* synthetic */ String[] a;
    public final /* synthetic */ xxc b;
    public final /* synthetic */ Runnable[] c;
    public final /* synthetic */ kl0 d;

    public n0d(String[] strArr, xxc xxcVar, Runnable[] runnableArr, kl0 kl0Var) {
        this.a = strArr;
        this.b = xxcVar;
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
