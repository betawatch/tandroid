// default package

import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r90 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h09 b;

    public /* synthetic */ r90(h09 h09Var, byte b) {
        this.a = b;
        this.b = h09Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        h09 h09Var = this.b;
        switch (b) {
            case 0:
                h09Var.b(true);
                break;
            case 1:
                h09Var.b(true);
                break;
            case 2:
                h09Var.b(true);
                break;
            default:
                h09Var.b(true);
                break;
        }
    }
}
