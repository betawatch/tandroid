// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class u9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String b;
    public final /* synthetic */ s9 c;
    public final /* synthetic */ sq2 d;

    public /* synthetic */ u9(sq2 sq2Var, String str, s9 s9Var, byte b) {
        this.a = b;
        this.d = sq2Var;
        this.b = str;
        this.c = s9Var;
    }

    public final void a(Object obj) {
        byte b = this.a;
        String str = this.b;
        sq2 sq2Var = this.d;
        s9 s9Var = this.c;
        switch (b) {
            case 0:
                Integer num = (Integer) sq2Var.b.get(str);
                if (num == null) {
                    uj4.n("Attempting to launch an unregistered ActivityResultLauncher with contract ", s9Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                    return;
                }
                sq2Var.d.add(str);
                try {
                    sq2Var.b(num.intValue(), s9Var, obj);
                    return;
                } catch (Exception e) {
                    sq2Var.d.remove(str);
                    throw e;
                }
            default:
                Integer num2 = (Integer) sq2Var.b.get(str);
                if (num2 == null) {
                    uj4.n("Attempting to launch an unregistered ActivityResultLauncher with contract ", s9Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                    return;
                }
                sq2Var.d.add(str);
                try {
                    sq2Var.b(num2.intValue(), s9Var, obj);
                    return;
                } catch (Exception e2) {
                    sq2Var.d.remove(str);
                    throw e2;
                }
        }
    }
}
