// default package

import android.content.Context;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class k23 implements az8 {
    public final /* synthetic */ byte a;
    public final or5 b;

    public /* synthetic */ k23(or5 or5Var, byte b) {
        this.a = b;
        this.b = or5Var;
    }

    @Override // az8
    public final Object get() {
        byte b = this.a;
        or5 or5Var = this.b;
        switch (b) {
            case 0:
                return new vy6((Context) or5Var.a, new pde(), new w9f((byte) 28), false, (byte) 26);
            default:
                String packageName = ((Context) or5Var.a).getPackageName();
                if (packageName != null) {
                    return packageName;
                }
                m6d.h("Cannot return null from a non-@Nullable @Provides method");
                return null;
        }
    }
}
