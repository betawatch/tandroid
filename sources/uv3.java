// default package

import android.text.Editable;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class uv3 implements qic {
    public final /* synthetic */ zv3 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ uv3(zv3 zv3Var, int i, int i2) {
        this.a = zv3Var;
        this.b = i;
        this.c = i2;
    }

    @Override // qic
    public final void a(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        zv3 zv3Var = this.a;
        Editable text = zv3Var.getText();
        int i = this.b;
        text.replace(i, this.c, charSequence);
        zv3Var.setSelection(i, charSequence.length() + i);
    }
}
