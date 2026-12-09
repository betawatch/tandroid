// default package

import android.text.Editable;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ew3 implements glc {
    public final /* synthetic */ jw3 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ ew3(jw3 jw3Var, int i, int i2) {
        this.a = jw3Var;
        this.b = i;
        this.c = i2;
    }

    @Override // glc
    public final void a(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        jw3 jw3Var = this.a;
        Editable text = jw3Var.getText();
        int i = this.b;
        text.replace(i, this.c, charSequence);
        jw3Var.setSelection(i, charSequence.length() + i);
    }
}
