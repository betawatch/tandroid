// default package

import android.content.Context;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class q43 implements w79 {
    public final /* synthetic */ byte a;
    public final lx5 b;

    public /* synthetic */ q43(lx5 lx5Var, byte b) {
        this.a = b;
        this.b = lx5Var;
    }

    @Override // w79
    public final Object get() {
        byte b = this.a;
        lx5 lx5Var = this.b;
        switch (b) {
            case 0:
                return new b57((Context) lx5Var.a, new gpe(), new klf((byte) 28), false, (byte) 27);
            default:
                String packageName = ((Context) lx5Var.a).getPackageName();
                if (packageName != null) {
                    return packageName;
                }
                hed.f("Cannot return null from a non-@Nullable @Provides method");
                return null;
        }
    }
}
