// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class twe implements TextWatcher {
    public final /* synthetic */ String[] a;
    public final /* synthetic */ lse b;
    public final /* synthetic */ Runnable[] c;
    public final /* synthetic */ wm0 d;

    public twe(String[] strArr, lse lseVar, Runnable[] runnableArr, wm0 wm0Var) {
        this.a = strArr;
        this.b = lseVar;
        this.c = runnableArr;
        this.d = wm0Var;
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
        wm0 wm0Var = this.d;
        an.r(wm0Var);
        an.i3(wm0Var, 1000L);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
