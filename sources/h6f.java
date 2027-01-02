// default package

import android.os.Build;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class h6f extends p89 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n6f b;

    public /* synthetic */ h6f(n6f n6fVar, byte b) {
        this.a = b;
        this.b = n6fVar;
    }

    @Override // p89
    public final void b(RecyclerView recyclerView, int i, int i2) {
        kr3 kr3Var;
        byte b = this.a;
        n6f n6fVar = this.b;
        switch (b) {
            case 0:
                n6fVar.H0();
                break;
            default:
                if (Build.VERSION.SDK_INT >= 31 && (kr3Var = n6fVar.l1) != null) {
                    kr3Var.f(i, i2);
                    n6fVar.G0();
                    break;
                }
                break;
        }
    }
}
