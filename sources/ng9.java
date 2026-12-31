// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ng9 {
    public static final /* synthetic */ Throwable a;
    public static final /* synthetic */ ng9 b;

    static {
        try {
            b = new ng9();
        } catch (Throwable th) {
            a = th;
        }
    }

    public static ng9 a() {
        String stringBuffer;
        ng9 ng9Var = b;
        if (ng9Var != null) {
            return ng9Var;
        }
        Throwable th = a;
        if (th == null) {
            stringBuffer = "com.googlecode.mp4parser.RequiresParseDetailAspect";
        } else {
            StringBuffer stringBuffer2 = new StringBuffer("Exception while initializing com.googlecode.mp4parser.RequiresParseDetailAspect: ");
            stringBuffer2.append(th);
            stringBuffer = stringBuffer2.toString();
        }
        yr7 yr7Var = new yr7(stringBuffer);
        yr7Var.a = th;
        throw yr7Var;
    }

    public static void b(sca scaVar) {
        Object obj = scaVar.c;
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
