// default package

import android.text.Editable;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uv3 implements pic {
    public final /* synthetic */ zv3 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ uv3(zv3 zv3Var, int i, int i2) {
        this.a = zv3Var;
        this.b = i;
        this.c = i2;
    }

    @Override // pic
    public final void a(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        zv3 zv3Var = this.a;
        Editable text = zv3Var.getText();
        int i = this.b;
        text.replace(i, this.c, charSequence);
        zv3Var.setSelection(i, charSequence.length() + i);
    }
}
