// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class abd implements TextWatcher {
    public final /* synthetic */ String[] a;
    public final /* synthetic */ mad b;
    public final /* synthetic */ Runnable[] c;
    public final /* synthetic */ zl0 d;

    public abd(String[] strArr, mad madVar, Runnable[] runnableArr, zl0 zl0Var) {
        this.a = strArr;
        this.b = madVar;
        this.c = runnableArr;
        this.d = zl0Var;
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
        zl0 zl0Var = this.d;
        cm.r(zl0Var);
        cm.g3(zl0Var, 1000L);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
