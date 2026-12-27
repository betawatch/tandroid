// default package

import android.content.Context;
import android.os.CancellationSignal;
import java.util.ArrayList;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class ff8 {
    public static void a(Context context, int i, xfe xfeVar) {
        if (z31.i) {
            context.getClass();
            om0 om0Var = new om0(context, (byte) 1);
            df dfVar = new df(3, null, context);
            dfVar.r(500L);
            ConnectionsManager.getInstance(i).sendRequestTyped(new sqc((byte) 7), new oc((byte) 0), new bg5(dfVar, xfeVar, om0Var, context, i));
        }
    }

    public static void b(boolean[] zArr, ou6 ou6Var, boolean z, om0 om0Var, Context context, int i, Runnable[] runnableArr, bhc bhcVar, TLRPC.TL_error tL_error) {
        if (zArr[0]) {
            return;
        }
        if (tL_error != null) {
            ou6Var.a(0L, null, tL_error.text);
            return;
        }
        try {
            x45 x45Var = new x45(new JSONObject(bhcVar.options.data).getJSONObject("publicKey").toString());
            ArrayList arrayList = new ArrayList();
            arrayList.add(x45Var);
            s45 s45Var = new s45(aq2.l(arrayList), !z);
            try {
                CancellationSignal cancellationSignal = new CancellationSignal();
                om0Var.e(context, s45Var, cancellationSignal, context.getMainExecutor(), new df8(ou6Var, context, i));
                runnableArr[0] = new ap4(cancellationSignal, (byte) 4);
            } catch (Exception e) {
                ou6Var.a(0L, null, e.getMessage());
            }
        } catch (Exception e2) {
            lk4.g(e2, true);
            ou6Var.a(0L, null, e2.getMessage());
        }
    }
}
