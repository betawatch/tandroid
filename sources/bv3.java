// default package

import android.text.Editable;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bv3 implements shc {
    public final /* synthetic */ gv3 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ bv3(gv3 gv3Var, int i, int i2) {
        this.a = gv3Var;
        this.b = i;
        this.c = i2;
    }

    @Override // shc
    public final void a(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        gv3 gv3Var = this.a;
        Editable text = gv3Var.getText();
        int i = this.b;
        text.replace(i, this.c, charSequence);
        gv3Var.setSelection(i, charSequence.length() + i);
    }
}
