// default package

import android.text.Editable;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sw3 implements xmc {
    public final /* synthetic */ xw3 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ sw3(xw3 xw3Var, int i, int i2) {
        this.a = xw3Var;
        this.b = i;
        this.c = i2;
    }

    @Override // xmc
    public final void a(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        xw3 xw3Var = this.a;
        Editable text = xw3Var.getText();
        int i = this.b;
        text.replace(i, this.c, charSequence);
        xw3Var.setSelection(i, charSequence.length() + i);
    }
}
