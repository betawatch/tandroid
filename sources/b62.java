// default package

import android.location.Location;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class b62 implements pv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h62 b;

    public /* synthetic */ b62(h62 h62Var, byte b) {
        this.a = b;
        this.b = h62Var;
    }

    @Override // pv2
    public final void accept(Object obj) {
        byte b = this.a;
        h62 h62Var = this.b;
        switch (b) {
            case 0:
                h62Var.h0((w45) obj);
                break;
            default:
                h62Var.o0((Location) obj);
                break;
        }
    }
}
