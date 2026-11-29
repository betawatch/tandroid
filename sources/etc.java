// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class etc implements TextWatcher {
    public final /* synthetic */ String[] a;
    public final /* synthetic */ xmc b;
    public final /* synthetic */ Runnable[] c;
    public final /* synthetic */ d94 d;

    public etc(String[] strArr, xmc xmcVar, Runnable[] runnableArr, d94 d94Var) {
        this.a = strArr;
        this.b = xmcVar;
        this.c = runnableArr;
        this.d = d94Var;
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
        d94 d94Var = this.d;
        hm.r(d94Var);
        hm.d3(d94Var, 1000L);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
