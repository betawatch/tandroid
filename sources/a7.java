// default package

import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class a7 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a8 b;

    public /* synthetic */ a7(a8 a8Var, byte b) {
        this.a = b;
        this.b = a8Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        a8 a8Var = this.b;
        switch (b) {
            case 0:
                a8Var.b();
                break;
            default:
                a8Var.b();
                break;
        }
    }
}
