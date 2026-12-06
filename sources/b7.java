// default package

import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class b7 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c8 b;

    public /* synthetic */ b7(c8 c8Var, byte b) {
        this.a = b;
        this.b = c8Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        c8 c8Var = this.b;
        switch (b) {
            case 0:
                c8Var.b();
                break;
            default:
                c8Var.b();
                break;
        }
    }
}
