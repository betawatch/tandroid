// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class byc implements TextWatcher {
    public final /* synthetic */ String[] a;
    public final /* synthetic */ bnc b;
    public final /* synthetic */ Runnable[] c;
    public final /* synthetic */ el0 d;

    public byc(String[] strArr, bnc bncVar, Runnable[] runnableArr, el0 el0Var) {
        this.a = strArr;
        this.b = bncVar;
        this.c = runnableArr;
        this.d = el0Var;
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
        el0 el0Var = this.d;
        ul.r(el0Var);
        ul.f3(el0Var, 1000L);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
