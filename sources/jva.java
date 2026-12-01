// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class jva {
    public static final /* synthetic */ int a = 0;

    static {
        Object bj9Var;
        Object bj9Var2;
        Exception exc = new Exception();
        String simpleName = k9d.class.getSimpleName();
        StackTraceElement stackTraceElement = exc.getStackTrace()[0];
        new StackTraceElement("_COROUTINE.".concat(simpleName), "_", stackTraceElement.getFileName(), stackTraceElement.getLineNumber());
        try {
            bj9Var = ag0.class.getCanonicalName();
        } catch (Throwable th) {
            bj9Var = new bj9(th);
        }
        if (cj9.a(bj9Var) != null) {
            bj9Var = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        try {
            bj9Var2 = jva.class.getCanonicalName();
        } catch (Throwable th2) {
            bj9Var2 = new bj9(th2);
        }
        if (cj9.a(bj9Var2) != null) {
            bj9Var2 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
    }
}
