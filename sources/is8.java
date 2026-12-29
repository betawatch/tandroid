// default package

import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class is8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h16 b;

    public /* synthetic */ is8(h16 h16Var, byte b) {
        this.a = b;
        this.b = h16Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        h16 h16Var = this.b;
        switch (b) {
            case 0:
                o41.e();
                h16Var.s();
                break;
            default:
                o41.e();
                h16Var.s();
                break;
        }
    }
}
