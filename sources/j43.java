// default package

import android.content.Context;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class j43 implements f59 {
    public final /* synthetic */ byte a;
    public final u9 b;

    public /* synthetic */ j43(u9 u9Var, byte b) {
        this.a = b;
        this.b = u9Var;
    }

    @Override // f59
    public final Object get() {
        byte b = this.a;
        u9 u9Var = this.b;
        switch (b) {
            case 0:
                return new j37((Context) u9Var.a, new yje(), new egf((byte) 28), false, (byte) 26);
            default:
                String packageName = ((Context) u9Var.a).getPackageName();
                if (packageName != null) {
                    return packageName;
                }
                c9d.i("Cannot return null from a non-@Nullable @Provides method");
                return null;
        }
    }
}
