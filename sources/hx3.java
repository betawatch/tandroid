// default package

import android.text.Editable;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hx3 implements d8f {
    public final /* synthetic */ nx3 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ hx3(nx3 nx3Var, int i, int i2) {
        this.a = nx3Var;
        this.b = i;
        this.c = i2;
    }

    @Override // d8f
    public final void a(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        nx3 nx3Var = this.a;
        Editable text = nx3Var.getText();
        int i = this.b;
        text.replace(i, this.c, charSequence);
        nx3Var.setSelection(i, charSequence.length() + i);
    }
}
