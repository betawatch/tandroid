// default package

import android.content.Context;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class u43 implements z59 {
    public final /* synthetic */ byte a;
    public final pd3 b;

    public /* synthetic */ u43(pd3 pd3Var, byte b) {
        this.a = b;
        this.b = pd3Var;
    }

    @Override // z59
    public final Object get() {
        byte b = this.a;
        pd3 pd3Var = this.b;
        switch (b) {
            case 0:
                return new v37((Context) pd3Var.b, new ule(), new yhf((byte) 28), false, (byte) 26);
            default:
                String packageName = ((Context) pd3Var.b).getPackageName();
                if (packageName != null) {
                    return packageName;
                }
                xad.f("Cannot return null from a non-@Nullable @Provides method");
                return null;
        }
    }
}
