// default package

import android.content.Context;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class a73 implements nd9 {
    public final /* synthetic */ byte a;
    public final v9 b;

    public /* synthetic */ a73(v9 v9Var, byte b) {
        this.a = b;
        this.b = v9Var;
    }

    @Override // nd9
    public final Object get() {
        byte b = this.a;
        v9 v9Var = this.b;
        switch (b) {
            case 0:
                return new z63(v9Var.a, (Object) new tad(), (Object) new mqf((byte) 29), (byte) 0);
            default:
                String packageName = ((Context) v9Var.a).getPackageName();
                if (packageName != null) {
                    return packageName;
                }
                pod.j("Cannot return null from a non-@Nullable @Provides method");
                return null;
        }
    }
}
