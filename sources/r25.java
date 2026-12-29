// default package

import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class r25 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t25 b;

    public /* synthetic */ r25(t25 t25Var, byte b) {
        this.a = b;
        this.b = t25Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        t25 t25Var = this.b;
        switch (b) {
            case 0:
                t25Var.c(null);
                break;
            default:
                t25Var.d();
                break;
        }
    }
}
