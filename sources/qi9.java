// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class qi9 {
    public static final /* synthetic */ Throwable a;
    public static final /* synthetic */ qi9 b;

    static {
        try {
            b = new qi9();
        } catch (Throwable th) {
            a = th;
        }
    }

    public static qi9 a() {
        String stringBuffer;
        qi9 qi9Var = b;
        if (qi9Var != null) {
            return qi9Var;
        }
        Throwable th = a;
        if (th == null) {
            stringBuffer = "com.googlecode.mp4parser.RequiresParseDetailAspect";
        } else {
            StringBuffer stringBuffer2 = new StringBuffer("Exception while initializing com.googlecode.mp4parser.RequiresParseDetailAspect: ");
            stringBuffer2.append(th);
            stringBuffer = stringBuffer2.toString();
        }
        us7 us7Var = new us7(stringBuffer);
        us7Var.a = th;
        throw us7Var;
    }

    public static void b(s6d s6dVar) {
        Object obj = s6dVar.c;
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
