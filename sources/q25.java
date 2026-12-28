// default package

import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q25 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s25 b;

    public /* synthetic */ q25(s25 s25Var, byte b) {
        this.a = b;
        this.b = s25Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        s25 s25Var = this.b;
        switch (b) {
            case 0:
                s25Var.c(null);
                break;
            default:
                s25Var.d();
                break;
        }
    }
}
