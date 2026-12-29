// default package

import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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
                dqa dqaVar = bt0Var.J;
                jfb jfbVar = bt0Var.a;
                dqaVar.a(jfbVar == null ? "" : jfbVar.E);
                break;
            default:
                bt0Var.J.b(bt0Var.a.E);
                break;
        }
    }
}
