// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class usc implements TextWatcher {
    public final /* synthetic */ String[] a;
    public final /* synthetic */ fmc b;
    public final /* synthetic */ Runnable[] c;
    public final /* synthetic */ j84 d;

    public usc(String[] strArr, fmc fmcVar, Runnable[] runnableArr, j84 j84Var) {
        this.a = strArr;
        this.b = fmcVar;
        this.c = runnableArr;
        this.d = j84Var;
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
        j84 j84Var = this.d;
        gl.r(j84Var);
        gl.e3(j84Var, 1000L);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
