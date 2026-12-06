// default package

import android.text.Editable;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class aw3 implements mkc {
    public final /* synthetic */ fw3 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ aw3(fw3 fw3Var, int i, int i2) {
        this.a = fw3Var;
        this.b = i;
        this.c = i2;
    }

    @Override // mkc
    public final void a(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        fw3 fw3Var = this.a;
        Editable text = fw3Var.getText();
        int i = this.b;
        text.replace(i, this.c, charSequence);
        fw3Var.setSelection(i, charSequence.length() + i);
    }
}
