// default package

import android.content.Context;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class u63 implements je9 {
    public final /* synthetic */ byte a;
    public final v9 b;

    public /* synthetic */ u63(v9 v9Var, byte b) {
        this.a = b;
        this.b = v9Var;
    }

    @Override // je9
    public final Object get() {
        byte b = this.a;
        v9 v9Var = this.b;
        switch (b) {
            case 0:
                return new t63(v9Var.a, (Object) new kve(), (Object) new bbh((byte) 29), (byte) 0);
            case 1:
                String packageName = ((Context) v9Var.a).getPackageName();
                if (packageName != null) {
                    return packageName;
                }
                yaf.i("Cannot return null from a non-@Nullable @Provides method");
                return null;
            default:
                return new dca(dca.d, (Context) v9Var.a, "com.google.android.datatransport.events");
        }
    }
}
