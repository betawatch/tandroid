// default package

import android.content.Context;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class obd {
    public static final obd b;
    public uk0 a;

    static {
        obd obdVar = new obd();
        obdVar.a = null;
        b = obdVar;
    }

    public static uk0 a(Context context) {
        uk0 uk0Var;
        obd obdVar = b;
        synchronized (obdVar) {
            uk0Var = obdVar.a;
            if (uk0Var == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                uk0Var = new uk0(context, false);
                obdVar.a = uk0Var;
            }
        }
        return uk0Var;
    }
}
