// default package

import android.content.Context;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class d43 implements u39 {
    public final /* synthetic */ byte a;
    public final ad3 b;

    public /* synthetic */ d43(ad3 ad3Var, byte b) {
        this.a = b;
        this.b = ad3Var;
    }

    @Override // u39
    public final Object get() {
        byte b = this.a;
        ad3 ad3Var = this.b;
        switch (b) {
            case 0:
                return new f27((Context) ad3Var.b, new fje(), new lff((byte) 28), false, (byte) 26);
            default:
                String packageName = ((Context) ad3Var.b).getPackageName();
                if (packageName != null) {
                    return packageName;
                }
                i8d.i("Cannot return null from a non-@Nullable @Provides method");
                return null;
        }
    }
}
