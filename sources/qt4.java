// default package

import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qt4 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ au4 b;

    public /* synthetic */ qt4(au4 au4Var, byte b) {
        this.a = b;
        this.b = au4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        au4 au4Var = this.b;
        switch (b) {
            case 0:
                au4Var.f();
                break;
            case 1:
                au4Var.f();
                break;
            default:
                au4Var.f();
                break;
        }
    }
}
