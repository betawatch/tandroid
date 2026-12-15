// default package

import android.content.Context;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class u43 implements a69 {
    public final /* synthetic */ byte a;
    public final pd3 b;

    public /* synthetic */ u43(pd3 pd3Var, byte b) {
        this.a = b;
        this.b = pd3Var;
    }

    @Override // a69
    public final Object get() {
        byte b = this.a;
        pd3 pd3Var = this.b;
        switch (b) {
            case 0:
                return new w37((Context) pd3Var.b, new wle(), new aif((byte) 28), false, (byte) 26);
            default:
                String packageName = ((Context) pd3Var.b).getPackageName();
                if (packageName != null) {
                    return packageName;
                }
                zad.f("Cannot return null from a non-@Nullable @Provides method");
                return null;
        }
    }
}
