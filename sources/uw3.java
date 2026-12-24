// default package

import android.text.Editable;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uw3 implements cqc {
    public final /* synthetic */ zw3 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ uw3(zw3 zw3Var, int i, int i2) {
        this.a = zw3Var;
        this.b = i;
        this.c = i2;
    }

    @Override // cqc
    public final void a(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        zw3 zw3Var = this.a;
        Editable text = zw3Var.getText();
        int i = this.b;
        text.replace(i, this.c, charSequence);
        zw3Var.setSelection(i, charSequence.length() + i);
    }
}
