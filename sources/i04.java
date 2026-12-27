// default package

import android.text.Editable;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i04 implements qhe {
    public final /* synthetic */ o04 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ i04(o04 o04Var, int i, int i2) {
        this.a = o04Var;
        this.b = i;
        this.c = i2;
    }

    @Override // qhe
    public final void a(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        o04 o04Var = this.a;
        Editable text = o04Var.getText();
        int i = this.b;
        text.replace(i, this.c, charSequence);
        o04Var.setSelection(i, charSequence.length() + i);
    }
}
