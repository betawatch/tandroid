// default package

import android.view.Menu;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class rtb implements q36, p36 {
    public final /* synthetic */ cw3 a;
    public final /* synthetic */ Menu b;

    public /* synthetic */ rtb(cw3 cw3Var, Menu menu) {
        this.a = cw3Var;
        this.b = menu;
    }

    @Override // q36
    public final void a(String str) {
        cw3 cw3Var = this.a;
        cw3Var.b = str;
        cw3Var.b(this.b);
    }

    @Override // p36
    public final void n(Exception exc) {
        if4.d("mlkit: failed to detect language in selection");
        if4.g(exc, true);
        cw3 cw3Var = this.a;
        cw3Var.b = null;
        cw3Var.b(this.b);
    }
}
