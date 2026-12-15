// default package

import android.text.Editable;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tw3 implements cnc {
    public final /* synthetic */ yw3 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ tw3(yw3 yw3Var, int i, int i2) {
        this.a = yw3Var;
        this.b = i;
        this.c = i2;
    }

    @Override // cnc
    public final void a(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        yw3 yw3Var = this.a;
        Editable text = yw3Var.getText();
        int i = this.b;
        text.replace(i, this.c, charSequence);
        yw3Var.setSelection(i, charSequence.length() + i);
    }
}
