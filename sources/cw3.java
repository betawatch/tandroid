// default package

import android.text.Editable;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class cw3 implements xkc {
    public final /* synthetic */ hw3 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ cw3(hw3 hw3Var, int i, int i2) {
        this.a = hw3Var;
        this.b = i;
        this.c = i2;
    }

    @Override // xkc
    public final void a(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        hw3 hw3Var = this.a;
        Editable text = hw3Var.getText();
        int i = this.b;
        text.replace(i, this.c, charSequence);
        hw3Var.setSelection(i, charSequence.length() + i);
    }
}
