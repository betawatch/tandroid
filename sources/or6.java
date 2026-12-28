// default package

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class or6 {
    public static boolean a = false;
    public static int b = 1;
    public static final lc c = new lc((byte) 1);

    public static synchronized int a(Context context) {
        synchronized (or6.class) {
            dvh.i(context, "Context is null");
            Log.d("or6", "preferredRenderer: null");
            if (a) {
                return 0;
            }
            try {
                mvg a2 = h4i.a(context);
                try {
                    qdg Z = a2.Z();
                    dvh.h(Z);
                    utg.a = Z;
                    qjh b0 = a2.b0();
                    if (zrg.a == null) {
                        dvh.i(b0, "delegate must not be null");
                        zrg.a = b0;
                    }
                    a = true;
                    try {
                        Parcel Q = a2.Q(a2.R(), 9);
                        int readInt = Q.readInt();
                        Q.recycle();
                        if (readInt == 2) {
                            b = 2;
                        }
                        oz7 oz7Var = new oz7(context);
                        Parcel R = a2.R();
                        yig.c(R, oz7Var);
                        R.writeInt(0);
                        a2.V(R, 10);
                    } catch (RemoteException e) {
                        Log.e("or6", "Failed to retrieve renderer type or log initialization.", e);
                    }
                    int i = b;
                    Log.d("or6", "loadedRenderer: ".concat(i != 1 ? i != 2 ? "null" : "LATEST" : "LEGACY"));
                    return 0;
                } catch (RemoteException e2) {
                    throw new vr2(e2);
                }
            } catch (n85 e3) {
                return e3.a;
            }
        }
    }

    public static Task b(Task task, Task task2) {
        CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource(cancellationTokenSource.getToken());
        ew2 ew2Var = new ew2((Object) taskCompletionSource, (Object) new AtomicBoolean(false), (Object) cancellationTokenSource, (byte) 1);
        lc lcVar = c;
        task.continueWithTask(lcVar, ew2Var);
        task2.continueWithTask(lcVar, ew2Var);
        return taskCompletionSource.getTask();
    }
}
