// default package

import android.text.Editable;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qw3 implements qmc {
    public final /* synthetic */ vw3 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ qw3(vw3 vw3Var, int i, int i2) {
        this.a = vw3Var;
        this.b = i;
        this.c = i2;
    }

    @Override // qmc
    public final void a(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        vw3 vw3Var = this.a;
        Editable text = vw3Var.getText();
        int i = this.b;
        text.replace(i, this.c, charSequence);
        vw3Var.setSelection(i, charSequence.length() + i);
    }
}
