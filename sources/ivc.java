// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class ivc implements TextWatcher {
    public final /* synthetic */ String[] a;
    public final /* synthetic */ olc b;
    public final /* synthetic */ Runnable[] c;
    public final /* synthetic */ g94 d;

    public ivc(String[] strArr, olc olcVar, Runnable[] runnableArr, g94 g94Var) {
        this.a = strArr;
        this.b = olcVar;
        this.c = runnableArr;
        this.d = g94Var;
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
        g94 g94Var = this.d;
        gl.r(g94Var);
        gl.e3(g94Var, 1000L);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
