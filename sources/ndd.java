// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class ndd implements TextWatcher {
    public final /* synthetic */ String[] a;
    public final /* synthetic */ a9d b;
    public final /* synthetic */ Runnable[] c;
    public final /* synthetic */ an0 d;

    public ndd(String[] strArr, a9d a9dVar, Runnable[] runnableArr, an0 an0Var) {
        this.a = strArr;
        this.b = a9dVar;
        this.c = runnableArr;
        this.d = an0Var;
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
        an0 an0Var = this.d;
        cn.r(an0Var);
        cn.h3(an0Var, 1000L);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
