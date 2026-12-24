// default package

import android.content.Context;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
                return new b57((Context) lx5Var.a, new gpe(), new llf((byte) 28), false, (byte) 27);
            default:
                String packageName = ((Context) lx5Var.a).getPackageName();
                if (packageName != null) {
                    return packageName;
                }
                hed.e("Cannot return null from a non-@Nullable @Provides method");
                return null;
        }
    }
}
