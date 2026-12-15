// default package

import android.content.Context;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class u43 implements c69 {
    public final /* synthetic */ byte a;
    public final pd3 b;

    public /* synthetic */ u43(pd3 pd3Var, byte b) {
        this.a = b;
        this.b = pd3Var;
    }

    @Override // c69
    public final Object get() {
        byte b = this.a;
        pd3 pd3Var = this.b;
        switch (b) {
            case 0:
                return new y37((Context) pd3Var.b, new yle(), new cif((byte) 28), false, (byte) 26);
            default:
                String packageName = ((Context) pd3Var.b).getPackageName();
                if (packageName != null) {
                    return packageName;
                }
                bbd.f("Cannot return null from a non-@Nullable @Provides method");
                return null;
        }
    }
}
