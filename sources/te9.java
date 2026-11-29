// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class te9 {
    public static final /* synthetic */ Throwable a;
    public static final /* synthetic */ te9 b;

    static {
        try {
            b = new te9();
        } catch (Throwable th) {
            a = th;
        }
    }

    public static te9 a() {
        String stringBuffer;
        te9 te9Var = b;
        if (te9Var != null) {
            return te9Var;
        }
        Throwable th = a;
        if (th == null) {
            stringBuffer = "com.googlecode.mp4parser.RequiresParseDetailAspect";
        } else {
            StringBuffer stringBuffer2 = new StringBuffer("Exception while initializing com.googlecode.mp4parser.RequiresParseDetailAspect: ");
            stringBuffer2.append(th);
            stringBuffer = stringBuffer2.toString();
        }
        ro7 ro7Var = new ro7(stringBuffer);
        ro7Var.a = th;
        throw ro7Var;
    }

    public static void b(t1d t1dVar) {
        Object obj = t1dVar.c;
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
