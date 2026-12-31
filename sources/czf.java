// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class czf implements TextWatcher {
    public final /* synthetic */ String[] a;
    public final /* synthetic */ psf b;
    public final /* synthetic */ Runnable[] c;
    public final /* synthetic */ ul0 d;

    public czf(String[] strArr, psf psfVar, Runnable[] runnableArr, ul0 ul0Var) {
        this.a = strArr;
        this.b = psfVar;
        this.c = runnableArr;
        this.d = ul0Var;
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
        ul0 ul0Var = this.d;
        pm.r(ul0Var);
        pm.i3(ul0Var, 1000L);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
