// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class uxc implements TextWatcher {
    public final /* synthetic */ String[] a;
    public final /* synthetic */ umc b;
    public final /* synthetic */ Runnable[] c;
    public final /* synthetic */ yk0 d;

    public uxc(String[] strArr, umc umcVar, Runnable[] runnableArr, yk0 yk0Var) {
        this.a = strArr;
        this.b = umcVar;
        this.c = runnableArr;
        this.d = yk0Var;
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
        yk0 yk0Var = this.d;
        pl.r(yk0Var);
        pl.f3(yk0Var, 1000L);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
