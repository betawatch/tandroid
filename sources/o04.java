// default package

import android.text.Editable;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o04 implements kyc {
    public final /* synthetic */ t04 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ o04(t04 t04Var, int i, int i2) {
        this.a = t04Var;
        this.b = i;
        this.c = i2;
    }

    @Override // kyc
    public final void a(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        t04 t04Var = this.a;
        Editable text = t04Var.getText();
        int i = this.b;
        text.replace(i, this.c, charSequence);
        t04Var.setSelection(i, charSequence.length() + i);
    }
}
