// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class lyc implements TextWatcher {
    public final /* synthetic */ String[] a;
    public final /* synthetic */ xvc b;
    public final /* synthetic */ Runnable[] c;
    public final /* synthetic */ kl0 d;

    public lyc(String[] strArr, xvc xvcVar, Runnable[] runnableArr, kl0 kl0Var) {
        this.a = strArr;
        this.b = xvcVar;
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
        am.r(kl0Var);
        am.g3(kl0Var, 1000L);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
