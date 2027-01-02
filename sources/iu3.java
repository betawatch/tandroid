// default package

import android.text.Editable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class iu3 implements xjf {
    public final /* synthetic */ ou3 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ iu3(ou3 ou3Var, int i, int i2) {
        this.a = ou3Var;
        this.b = i;
        this.c = i2;
    }

    @Override // xjf
    public final void a(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        ou3 ou3Var = this.a;
        Editable text = ou3Var.getText();
        int i = this.b;
        text.replace(i, this.c, charSequence);
        ou3Var.setSelection(i, charSequence.length() + i);
    }
}
