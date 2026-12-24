// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class mwa extends lp9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jxa b;

    public /* synthetic */ mwa(jxa jxaVar, byte b) {
        this.a = b;
        this.b = jxaVar;
    }

    @Override // lp9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        a51 a51Var;
        byte b = this.a;
        jxa jxaVar = this.b;
        switch (b) {
            case 0:
                if (i2 != 0) {
                    jxaVar.Q0();
                    jxaVar.k2 = jxaVar.j2;
                }
                w51 w51Var = w51.x;
                if (w51Var != null && (a51Var = w51Var.e) != null && (a51Var.getParent() instanceof View) && ((View) w51.x.e.getParent()).getParent() == jxaVar.v1) {
                    w51.e();
                    break;
                }
                break;
            case 1:
                if (i2 != 0) {
                    jxaVar.Q0();
                    jxaVar.k2 = jxaVar.j2;
                    break;
                }
                break;
            default:
                if (i2 != 0) {
                    jxaVar.Q0();
                    jxaVar.k2 = jxaVar.j2;
                    break;
                }
                break;
        }
    }
}
