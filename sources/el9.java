// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class el9 {
    public static final /* synthetic */ Throwable a;
    public static final /* synthetic */ el9 b;

    static {
        try {
            b = new el9();
        } catch (Throwable th) {
            a = th;
        }
    }

    public static el9 a() {
        String stringBuffer;
        el9 el9Var = b;
        if (el9Var != null) {
            return el9Var;
        }
        Throwable th = a;
        if (th == null) {
            stringBuffer = "com.googlecode.mp4parser.RequiresParseDetailAspect";
        } else {
            StringBuffer stringBuffer2 = new StringBuffer("Exception while initializing com.googlecode.mp4parser.RequiresParseDetailAspect: ");
            stringBuffer2.append(th);
            stringBuffer = stringBuffer2.toString();
        }
        wu7 wu7Var = new wu7(stringBuffer);
        wu7Var.a = th;
        throw wu7Var;
    }

    public static void b(cia ciaVar) {
        Object obj = ciaVar.c;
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
