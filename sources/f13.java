// default package

import android.content.Context;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class f13 implements ny8 {
    public final /* synthetic */ byte a;
    public final kg4 b;

    public /* synthetic */ f13(kg4 kg4Var, byte b) {
        this.a = b;
        this.b = kg4Var;
    }

    @Override // ny8
    public final Object get() {
        byte b = this.a;
        kg4 kg4Var = this.b;
        switch (b) {
            case 0:
                return new qg2(kg4Var.a, (Object) new sxf(), (Object) new rhf(), (byte) 6);
            default:
                String packageName = ((Context) kg4Var.a).getPackageName();
                if (packageName != null) {
                    return packageName;
                }
                tag.j("Cannot return null from a non-@Nullable @Provides method");
                return null;
        }
    }
}
