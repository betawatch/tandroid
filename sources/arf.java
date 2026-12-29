// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class arf implements TextWatcher {
    public final /* synthetic */ String[] a;
    public final /* synthetic */ lkf b;
    public final /* synthetic */ Runnable[] c;
    public final /* synthetic */ am0 d;

    public arf(String[] strArr, lkf lkfVar, Runnable[] runnableArr, am0 am0Var) {
        this.a = strArr;
        this.b = lkfVar;
        this.c = runnableArr;
        this.d = am0Var;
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
        am0 am0Var = this.d;
        nm.r(am0Var);
        nm.i3(am0Var, 1000L);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
