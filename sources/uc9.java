// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class uc9 {
    public static final /* synthetic */ Throwable a;
    public static final /* synthetic */ uc9 b;

    static {
        try {
            b = new uc9();
        } catch (Throwable th) {
            a = th;
        }
    }

    public static uc9 a() {
        String stringBuffer;
        uc9 uc9Var = b;
        if (uc9Var != null) {
            return uc9Var;
        }
        Throwable th = a;
        if (th == null) {
            stringBuffer = "com.googlecode.mp4parser.RequiresParseDetailAspect";
        } else {
            StringBuffer stringBuffer2 = new StringBuffer("Exception while initializing com.googlecode.mp4parser.RequiresParseDetailAspect: ");
            stringBuffer2.append(th);
            stringBuffer = stringBuffer2.toString();
        }
        kp7 kp7Var = new kp7(stringBuffer);
        kp7Var.a = th;
        throw kp7Var;
    }

    public static void b(m7g m7gVar) {
        Object obj = m7gVar.c;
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
