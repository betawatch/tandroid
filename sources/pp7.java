// default package

import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class pp7 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rq7 b;

    public /* synthetic */ pp7(rq7 rq7Var, byte b) {
        this.a = b;
        this.b = rq7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        rq7 rq7Var = this.b;
        switch (b) {
            case 0:
                rq7Var.k1();
                break;
            default:
                rq7Var.finishPreviewFragment();
                break;
        }
    }
}
