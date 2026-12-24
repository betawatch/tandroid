// default package

import android.content.Context;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class c73 implements me9 {
    public final /* synthetic */ byte a;
    public final v9 b;

    public /* synthetic */ c73(v9 v9Var, byte b) {
        this.a = b;
        this.b = v9Var;
    }

    @Override // me9
    public final Object get() {
        byte b = this.a;
        v9 v9Var = this.b;
        switch (b) {
            case 0:
                return new b73(v9Var.a, (Object) new dcd(), (Object) new vrf((byte) 29), (byte) 0);
            default:
                String packageName = ((Context) v9Var.a).getPackageName();
                if (packageName != null) {
                    return packageName;
                }
                uod.j("Cannot return null from a non-@Nullable @Provides method");
                return null;
        }
    }
}
