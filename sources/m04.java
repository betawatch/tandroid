// default package

import android.text.Editable;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class m04 implements cxc {
    public final /* synthetic */ r04 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ m04(r04 r04Var, int i, int i2) {
        this.a = r04Var;
        this.b = i;
        this.c = i2;
    }

    @Override // cxc
    public final void a(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        r04 r04Var = this.a;
        Editable text = r04Var.getText();
        int i = this.b;
        text.replace(i, this.c, charSequence);
        r04Var.setSelection(i, charSequence.length() + i);
    }
}
