// default package

import android.text.Editable;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tw3 implements zmc {
    public final /* synthetic */ yw3 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ tw3(yw3 yw3Var, int i, int i2) {
        this.a = yw3Var;
        this.b = i;
        this.c = i2;
    }

    @Override // zmc
    public final void a(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        yw3 yw3Var = this.a;
        Editable text = yw3Var.getText();
        int i = this.b;
        text.replace(i, this.c, charSequence);
        yw3Var.setSelection(i, charSequence.length() + i);
    }
}
