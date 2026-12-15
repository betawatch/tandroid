// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class cl9 {
    public static final /* synthetic */ Throwable a;
    public static final /* synthetic */ cl9 b;

    static {
        try {
            b = new cl9();
        } catch (Throwable th) {
            a = th;
        }
    }

    public static cl9 a() {
        String stringBuffer;
        cl9 cl9Var = b;
        if (cl9Var != null) {
            return cl9Var;
        }
        Throwable th = a;
        if (th == null) {
            stringBuffer = "com.googlecode.mp4parser.RequiresParseDetailAspect";
        } else {
            StringBuffer stringBuffer2 = new StringBuffer("Exception while initializing com.googlecode.mp4parser.RequiresParseDetailAspect: ");
            stringBuffer2.append(th);
            stringBuffer = stringBuffer2.toString();
        }
        uu7 uu7Var = new uu7(stringBuffer);
        uu7Var.a = th;
        throw uu7Var;
    }

    public static void b(aia aiaVar) {
        Object obj = aiaVar.c;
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
