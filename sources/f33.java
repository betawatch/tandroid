// default package

import android.content.Context;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class f33 implements n19 {
    public final /* synthetic */ byte a;
    public final ot5 b;

    public /* synthetic */ f33(ot5 ot5Var, byte b) {
        this.a = b;
        this.b = ot5Var;
    }

    @Override // n19
    public final Object get() {
        byte b = this.a;
        ot5 ot5Var = this.b;
        switch (b) {
            case 0:
                return new u07((Context) ot5Var.a, new nge(), new rcf((byte) 28), false, (byte) 26);
            case 1:
                String packageName = ((Context) ot5Var.a).getPackageName();
                if (packageName != null) {
                    return packageName;
                }
                u5d.j("Cannot return null from a non-@Nullable @Provides method");
                return null;
            default:
                return new bz9(bz9.d, (Context) ot5Var.a, "com.google.android.datatransport.events");
        }
    }
}
