// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class hvc implements TextWatcher {
    public final /* synthetic */ String[] a;
    public final /* synthetic */ roc b;
    public final /* synthetic */ Runnable[] c;
    public final /* synthetic */ h94 d;

    public hvc(String[] strArr, roc rocVar, Runnable[] runnableArr, h94 h94Var) {
        this.a = strArr;
        this.b = rocVar;
        this.c = runnableArr;
        this.d = h94Var;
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
        h94 h94Var = this.d;
        gl.r(h94Var);
        gl.e3(h94Var, 1000L);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
