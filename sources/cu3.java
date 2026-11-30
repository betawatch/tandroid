// default package

import android.text.Editable;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cu3 implements gfc {
    public final /* synthetic */ hu3 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ cu3(hu3 hu3Var, int i, int i2) {
        this.a = hu3Var;
        this.b = i;
        this.c = i2;
    }

    @Override // gfc
    public final void a(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        hu3 hu3Var = this.a;
        Editable text = hu3Var.getText();
        int i = this.b;
        text.replace(i, this.c, charSequence);
        hu3Var.setSelection(i, charSequence.length() + i);
    }
}
