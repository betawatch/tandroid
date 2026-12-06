// default package

import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class a80 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cq8 b;

    public /* synthetic */ a80(cq8 cq8Var, byte b) {
        this.a = b;
        this.b = cq8Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        cq8 cq8Var = this.b;
        switch (b) {
            case 0:
                cq8Var.b(true);
                break;
            case 1:
                cq8Var.b(true);
                break;
            case 2:
                cq8Var.b(true);
                break;
            default:
                cq8Var.b(true);
                break;
        }
    }
}
