// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class ccd implements TextWatcher {
    public final /* synthetic */ String[] a;
    public final /* synthetic */ l9d b;
    public final /* synthetic */ Runnable[] c;
    public final /* synthetic */ zm0 d;

    public ccd(String[] strArr, l9d l9dVar, Runnable[] runnableArr, zm0 zm0Var) {
        this.a = strArr;
        this.b = l9dVar;
        this.c = runnableArr;
        this.d = zm0Var;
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
        zm0 zm0Var = this.d;
        cn.r(zm0Var);
        cn.h3(zm0Var, 1000L);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
