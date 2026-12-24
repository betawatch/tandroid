// default package

import android.os.Build;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class gkc extends lp9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qkc b;

    public /* synthetic */ gkc(qkc qkcVar, byte b) {
        this.a = b;
        this.b = qkcVar;
    }

    @Override // lp9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        qx3 qx3Var;
        byte b = this.a;
        qkc qkcVar = this.b;
        switch (b) {
            case 0:
                qkcVar.H0();
                break;
            default:
                if (Build.VERSION.SDK_INT >= 31 && (qx3Var = qkcVar.l1) != null) {
                    qx3Var.f(i, i2);
                    qkcVar.G0();
                    break;
                }
                break;
        }
    }
}
