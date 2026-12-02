// default package

import android.text.Editable;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class av3 implements vhc {
    public final /* synthetic */ fv3 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ av3(fv3 fv3Var, int i, int i2) {
        this.a = fv3Var;
        this.b = i;
        this.c = i2;
    }

    @Override // vhc
    public final void a(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        fv3 fv3Var = this.a;
        Editable text = fv3Var.getText();
        int i = this.b;
        text.replace(i, this.c, charSequence);
        fv3Var.setSelection(i, charSequence.length() + i);
    }
}
