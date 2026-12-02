// default package

import android.text.Editable;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class av3 implements vhc {
    public final /* synthetic */ fv3 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ av3(fv3 fv3Var, int i, int i2) {
        this.a = fv3Var;
        this.b = i;
        this.c = i2;
    }

    @Override // vhc
    public final void a(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        fv3 fv3Var = this.a;
        Editable text = fv3Var.getText();
        int i = this.b;
        text.replace(i, this.c, charSequence);
        fv3Var.setSelection(i, charSequence.length() + i);
    }
}
