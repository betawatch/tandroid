// default package

import android.text.Editable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h04 implements ege {
    public final /* synthetic */ n04 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ h04(n04 n04Var, int i, int i2) {
        this.a = n04Var;
        this.b = i;
        this.c = i2;
    }

    @Override // ege
    public final void a(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        n04 n04Var = this.a;
        Editable text = n04Var.getText();
        int i = this.b;
        text.replace(i, this.c, charSequence);
        n04Var.setSelection(i, charSequence.length() + i);
    }
}
