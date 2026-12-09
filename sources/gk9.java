// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class gk9 {
    public static final /* synthetic */ Throwable a;
    public static final /* synthetic */ gk9 b;

    static {
        try {
            b = new gk9();
        } catch (Throwable th) {
            a = th;
        }
    }

    public static gk9 a() {
        String stringBuffer;
        gk9 gk9Var = b;
        if (gk9Var != null) {
            return gk9Var;
        }
        Throwable th = a;
        if (th == null) {
            stringBuffer = "com.googlecode.mp4parser.RequiresParseDetailAspect";
        } else {
            StringBuffer stringBuffer2 = new StringBuffer("Exception while initializing com.googlecode.mp4parser.RequiresParseDetailAspect: ");
            stringBuffer2.append(th);
            stringBuffer = stringBuffer2.toString();
        }
        gu7 gu7Var = new gu7(stringBuffer);
        gu7Var.a = th;
        throw gu7Var;
    }

    public static void b(uga ugaVar) {
        Object obj = ugaVar.c;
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
