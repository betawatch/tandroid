// default package

import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bg5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lz7 b;

    public /* synthetic */ bg5(lz7 lz7Var, byte b) {
        this.a = b;
        this.b = lz7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        lz7 lz7Var = this.b;
        switch (b) {
            case 0:
                lz7Var.dismiss();
                break;
            default:
                lz7Var.dismiss();
                break;
        }
    }
}
