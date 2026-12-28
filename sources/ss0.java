// default package

import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ss0 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bt0 b;

    public /* synthetic */ ss0(bt0 bt0Var, byte b) {
        this.a = b;
        this.b = bt0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        bt0 bt0Var = this.b;
        switch (b) {
            case 0:
                koa koaVar = bt0Var.J;
                qdb qdbVar = bt0Var.a;
                koaVar.a(qdbVar == null ? "" : qdbVar.E);
                break;
            default:
                bt0Var.J.b(bt0Var.a.E);
                break;
        }
    }
}
