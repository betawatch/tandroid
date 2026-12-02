// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class dwc implements TextWatcher {
    public final /* synthetic */ String[] a;
    public final /* synthetic */ jmc b;
    public final /* synthetic */ Runnable[] c;
    public final /* synthetic */ ba4 d;

    public dwc(String[] strArr, jmc jmcVar, Runnable[] runnableArr, ba4 ba4Var) {
        this.a = strArr;
        this.b = jmcVar;
        this.c = runnableArr;
        this.d = ba4Var;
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
        ba4 ba4Var = this.d;
        ol.r(ba4Var);
        ol.e3(ba4Var, 1000L);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
