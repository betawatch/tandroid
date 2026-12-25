// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ss9 {
    public static final /* synthetic */ Throwable a;
    public static final /* synthetic */ ss9 b;

    static {
        try {
            b = new ss9();
        } catch (Throwable th) {
            a = th;
        }
    }

    public static ss9 a() {
        String stringBuffer;
        ss9 ss9Var = b;
        if (ss9Var != null) {
            return ss9Var;
        }
        Throwable th = a;
        if (th == null) {
            stringBuffer = "com.googlecode.mp4parser.RequiresParseDetailAspect";
        } else {
            StringBuffer stringBuffer2 = new StringBuffer("Exception while initializing com.googlecode.mp4parser.RequiresParseDetailAspect: ");
            stringBuffer2.append(th);
            stringBuffer = stringBuffer2.toString();
        }
        x18 x18Var = new x18(stringBuffer);
        x18Var.a = th;
        throw x18Var;
    }

    public static void b(qqa qqaVar) {
        Object obj = qqaVar.c;
        if (obj instanceof y1) {
            if (((y1) obj).isParsed()) {
                return;
            }
            ((y1) obj).parseDetails();
        } else {
            throw new RuntimeException("Only methods in subclasses of " + y1.class.getName() + " can  be annotated with ParseDetail");
        }
    }
}
