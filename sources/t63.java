// default package

import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class t63 implements jd9 {
    public final /* synthetic */ byte a;
    public final v9 b;

    public /* synthetic */ t63(v9 v9Var, byte b) {
        this.a = b;
        this.b = v9Var;
    }

    @Override // jd9
    public final Object get() {
        byte b = this.a;
        v9 v9Var = this.b;
        switch (b) {
            case 0:
                return new s63(v9Var.a, (Object) new wte(), (Object) new m9h((byte) 29), (byte) 0);
            case 1:
                String packageName = ((Context) v9Var.a).getPackageName();
                if (packageName != null) {
                    return packageName;
                }
                j9f.i("Cannot return null from a non-@Nullable @Provides method");
                return null;
            default:
                return new eba(eba.d, (Context) v9Var.a, "com.google.android.datatransport.events");
        }
    }
}
