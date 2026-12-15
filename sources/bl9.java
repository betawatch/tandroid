// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class bl9 {
    public static final /* synthetic */ Throwable a;
    public static final /* synthetic */ bl9 b;

    static {
        try {
            b = new bl9();
        } catch (Throwable th) {
            a = th;
        }
    }

    public static bl9 a() {
        String stringBuffer;
        bl9 bl9Var = b;
        if (bl9Var != null) {
            return bl9Var;
        }
        Throwable th = a;
        if (th == null) {
            stringBuffer = "com.googlecode.mp4parser.RequiresParseDetailAspect";
        } else {
            StringBuffer stringBuffer2 = new StringBuffer("Exception while initializing com.googlecode.mp4parser.RequiresParseDetailAspect: ");
            stringBuffer2.append(th);
            stringBuffer = stringBuffer2.toString();
        }
        tu7 tu7Var = new tu7(stringBuffer);
        tu7Var.a = th;
        throw tu7Var;
    }

    public static void b(zha zhaVar) {
        Object obj = zhaVar.c;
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
