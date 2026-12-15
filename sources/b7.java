// default package

import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b7 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c8 b;

    public /* synthetic */ b7(c8 c8Var, byte b) {
        this.a = b;
        this.b = c8Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        c8 c8Var = this.b;
        switch (b) {
            case 0:
                c8Var.b();
                break;
            default:
                c8Var.b();
                break;
        }
    }
}
