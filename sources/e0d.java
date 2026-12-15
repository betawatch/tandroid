// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class e0d implements TextWatcher {
    public final /* synthetic */ String[] a;
    public final /* synthetic */ qxc b;
    public final /* synthetic */ Runnable[] c;
    public final /* synthetic */ kl0 d;

    public e0d(String[] strArr, qxc qxcVar, Runnable[] runnableArr, kl0 kl0Var) {
        this.a = strArr;
        this.b = qxcVar;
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
