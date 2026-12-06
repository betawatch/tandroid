// default package

import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class pq7 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rr7 b;

    public /* synthetic */ pq7(rr7 rr7Var, byte b) {
        this.a = b;
        this.b = rr7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        rr7 rr7Var = this.b;
        switch (b) {
            case 0:
                rr7Var.d1();
                break;
            default:
                rr7Var.finishPreviewFragment();
                break;
        }
    }
}
