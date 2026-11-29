// default package

import android.content.Context;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class h33 implements jz8 {
    public final /* synthetic */ byte a;
    public final js5 b;

    public /* synthetic */ h33(js5 js5Var, byte b) {
        this.a = b;
        this.b = js5Var;
    }

    @Override // jz8
    public final Object get() {
        byte b = this.a;
        js5 js5Var = this.b;
        switch (b) {
            case 0:
                return new oz6((Context) js5Var.a, new dee(), new iaf((byte) 28), false, (byte) 26);
            default:
                String packageName = ((Context) js5Var.a).getPackageName();
                if (packageName != null) {
                    return packageName;
                }
                w3d.j("Cannot return null from a non-@Nullable @Provides method");
                return null;
        }
    }
}
