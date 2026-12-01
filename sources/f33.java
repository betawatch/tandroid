// default package

import android.content.Context;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class f33 implements m19 {
    public final /* synthetic */ byte a;
    public final pt5 b;

    public /* synthetic */ f33(pt5 pt5Var, byte b) {
        this.a = b;
        this.b = pt5Var;
    }

    @Override // m19
    public final Object get() {
        byte b = this.a;
        pt5 pt5Var = this.b;
        switch (b) {
            case 0:
                return new v07((Context) pt5Var.a, new mge(), new qcf((byte) 28), false, (byte) 26);
            case 1:
                String packageName = ((Context) pt5Var.a).getPackageName();
                if (packageName != null) {
                    return packageName;
                }
                s5d.j("Cannot return null from a non-@Nullable @Provides method");
                return null;
            default:
                return new az9(az9.d, (Context) pt5Var.a, "com.google.android.datatransport.events");
        }
    }
}
