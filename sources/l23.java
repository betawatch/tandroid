// default package

import android.content.Context;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class l23 implements j09 {
    public final /* synthetic */ byte a;
    public final rs5 b;

    public /* synthetic */ l23(rs5 rs5Var, byte b) {
        this.a = b;
        this.b = rs5Var;
    }

    @Override // j09
    public final Object get() {
        byte b = this.a;
        rs5 rs5Var = this.b;
        switch (b) {
            case 0:
                return new wz6((Context) rs5Var.a, new jfe(), new obf((byte) 28), false, (byte) 26);
            default:
                String packageName = ((Context) rs5Var.a).getPackageName();
                if (packageName != null) {
                    return packageName;
                }
                p4d.j("Cannot return null from a non-@Nullable @Provides method");
                return null;
        }
    }
}
