// default package

import android.text.Editable;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bv3 implements rfc {
    public final /* synthetic */ gv3 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ bv3(gv3 gv3Var, int i, int i2) {
        this.a = gv3Var;
        this.b = i;
        this.c = i2;
    }

    @Override // rfc
    public final void a(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        gv3 gv3Var = this.a;
        Editable text = gv3Var.getText();
        int i = this.b;
        text.replace(i, this.c, charSequence);
        gv3Var.setSelection(i, charSequence.length() + i);
    }
}
