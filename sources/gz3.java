// default package

import android.text.Editable;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gz3 implements yvc {
    public final /* synthetic */ lz3 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ gz3(lz3 lz3Var, int i, int i2) {
        this.a = lz3Var;
        this.b = i;
        this.c = i2;
    }

    @Override // yvc
    public final void a(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        lz3 lz3Var = this.a;
        Editable text = lz3Var.getText();
        int i = this.b;
        text.replace(i, this.c, charSequence);
        lz3Var.setSelection(i, charSequence.length() + i);
    }
}
