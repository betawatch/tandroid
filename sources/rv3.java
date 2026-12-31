// default package

import android.text.Editable;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class rv3 implements yjf {
    public final /* synthetic */ xv3 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ rv3(xv3 xv3Var, int i, int i2) {
        this.a = xv3Var;
        this.b = i;
        this.c = i2;
    }

    @Override // yjf
    public final void a(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        xv3 xv3Var = this.a;
        Editable text = xv3Var.getText();
        int i = this.b;
        text.replace(i, this.c, charSequence);
        xv3Var.setSelection(i, charSequence.length() + i);
    }
}
