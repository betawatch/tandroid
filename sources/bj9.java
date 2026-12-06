// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class bj9 {
    public static final /* synthetic */ Throwable a;
    public static final /* synthetic */ bj9 b;

    static {
        try {
            b = new bj9();
        } catch (Throwable th) {
            a = th;
        }
    }

    public static bj9 a() {
        String stringBuffer;
        bj9 bj9Var = b;
        if (bj9Var != null) {
            return bj9Var;
        }
        Throwable th = a;
        if (th == null) {
            stringBuffer = "com.googlecode.mp4parser.RequiresParseDetailAspect";
        } else {
            StringBuffer stringBuffer2 = new StringBuffer("Exception while initializing com.googlecode.mp4parser.RequiresParseDetailAspect: ");
            stringBuffer2.append(th);
            stringBuffer = stringBuffer2.toString();
        }
        bt7 bt7Var = new bt7(stringBuffer);
        bt7Var.a = th;
        throw bt7Var;
    }

    public static void b(z6d z6dVar) {
        Object obj = z6dVar.c;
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
