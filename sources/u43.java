// default package

import android.content.Context;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class u43 implements w59 {
    public final /* synthetic */ byte a;
    public final pd3 b;

    public /* synthetic */ u43(pd3 pd3Var, byte b) {
        this.a = b;
        this.b = pd3Var;
    }

    @Override // w59
    public final Object get() {
        byte b = this.a;
        pd3 pd3Var = this.b;
        switch (b) {
            case 0:
                return new s37((Context) pd3Var.b, new kle(), new ohf((byte) 28), false, (byte) 26);
            default:
                String packageName = ((Context) pd3Var.b).getPackageName();
                if (packageName != null) {
                    return packageName;
                }
                oad.f("Cannot return null from a non-@Nullable @Provides method");
                return null;
        }
    }
}
