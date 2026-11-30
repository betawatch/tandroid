// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class qf9 {
    public static final /* synthetic */ Throwable a;
    public static final /* synthetic */ qf9 b;

    static {
        try {
            b = new qf9();
        } catch (Throwable th) {
            a = th;
        }
    }

    public static qf9 a() {
        String stringBuffer;
        qf9 qf9Var = b;
        if (qf9Var != null) {
            return qf9Var;
        }
        Throwable th = a;
        if (th == null) {
            stringBuffer = "com.googlecode.mp4parser.RequiresParseDetailAspect";
        } else {
            StringBuffer stringBuffer2 = new StringBuffer("Exception while initializing com.googlecode.mp4parser.RequiresParseDetailAspect: ");
            stringBuffer2.append(th);
            stringBuffer = stringBuffer2.toString();
        }
        op7 op7Var = new op7(stringBuffer);
        op7Var.a = th;
        throw op7Var;
    }

    public static void b(a3d a3dVar) {
        Object obj = a3dVar.c;
        if (obj instanceof z1) {
            if (((z1) obj).isParsed()) {
                return;
            }
            ((z1) obj).parseDetails();
        } else {
            throw new RuntimeException("Only methods in subclasses of " + z1.class.getName() + " can  be annotated with ParseDetail");
        }
    }
}
