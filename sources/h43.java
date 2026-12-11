// default package

import android.content.Context;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class h43 implements u49 {
    public final /* synthetic */ byte a;
    public final w64 b;

    public /* synthetic */ h43(w64 w64Var, byte b) {
        this.a = b;
        this.b = w64Var;
    }

    @Override // u49
    public final Object get() {
        byte b = this.a;
        w64 w64Var = this.b;
        switch (b) {
            case 0:
                return new x27((Context) w64Var.b, new rje(), new wff((byte) 28), false, (byte) 26);
            default:
                String packageName = ((Context) w64Var.b).getPackageName();
                if (packageName != null) {
                    return packageName;
                }
                t8d.i("Cannot return null from a non-@Nullable @Provides method");
                return null;
        }
    }
}
