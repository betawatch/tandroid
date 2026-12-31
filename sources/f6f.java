// default package

import android.os.Build;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class f6f extends hc9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l6f b;

    public /* synthetic */ f6f(l6f l6fVar, byte b) {
        this.a = b;
        this.b = l6fVar;
    }

    @Override // hc9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        ts3 ts3Var;
        byte b = this.a;
        l6f l6fVar = this.b;
        switch (b) {
            case 0:
                l6fVar.H0();
                break;
            default:
                if (Build.VERSION.SDK_INT >= 31 && (ts3Var = l6fVar.l1) != null) {
                    ts3Var.f(i, i2);
                    l6fVar.F0();
                    break;
                }
                break;
        }
    }
}
