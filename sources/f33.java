// default package

import android.content.Context;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
