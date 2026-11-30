// default package

import android.text.Editable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gu3 implements ngc {
    public final /* synthetic */ lu3 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ gu3(lu3 lu3Var, int i, int i2) {
        this.a = lu3Var;
        this.b = i;
        this.c = i2;
    }

    @Override // ngc
    public final void a(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        lu3 lu3Var = this.a;
        Editable text = lu3Var.getText();
        int i = this.b;
        text.replace(i, this.c, charSequence);
        lu3Var.setSelection(i, charSequence.length() + i);
    }
}
