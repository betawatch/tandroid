// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class ug9 {
    public static final /* synthetic */ Throwable a;
    public static final /* synthetic */ ug9 b;

    static {
        try {
            b = new ug9();
        } catch (Throwable th) {
            a = th;
        }
    }

    public static ug9 a() {
        String stringBuffer;
        ug9 ug9Var = b;
        if (ug9Var != null) {
            return ug9Var;
        }
        Throwable th = a;
        if (th == null) {
            stringBuffer = "com.googlecode.mp4parser.RequiresParseDetailAspect";
        } else {
            StringBuffer stringBuffer2 = new StringBuffer("Exception while initializing com.googlecode.mp4parser.RequiresParseDetailAspect: ");
            stringBuffer2.append(th);
            stringBuffer = stringBuffer2.toString();
        }
        rq7 rq7Var = new rq7(stringBuffer);
        rq7Var.a = th;
        throw rq7Var;
    }

    public static void b(e4d e4dVar) {
        Object obj = e4dVar.c;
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
