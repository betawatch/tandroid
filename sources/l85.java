// default package

import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class l85 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dq7 b;

    public /* synthetic */ l85(dq7 dq7Var, byte b) {
        this.a = b;
        this.b = dq7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        dq7 dq7Var = this.b;
        switch (b) {
            case 0:
                dq7Var.dismiss();
                break;
            default:
                dq7Var.dismiss();
                break;
        }
    }
}
