// default package

import android.text.Editable;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ix3 implements ubf {
    public final /* synthetic */ ox3 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ ix3(ox3 ox3Var, int i, int i2) {
        this.a = ox3Var;
        this.b = i;
        this.c = i2;
    }

    @Override // ubf
    public final void a(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        ox3 ox3Var = this.a;
        Editable text = ox3Var.getText();
        int i = this.b;
        text.replace(i, this.c, charSequence);
        ox3Var.setSelection(i, charSequence.length() + i);
    }
}
