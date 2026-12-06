// default package

import android.content.Context;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public interface m43 {
    boolean isAvailableOnDevice();

    void onCreateCredential(Context context, d33 d33Var, CancellationSignal cancellationSignal, Executor executor, j43 j43Var);

    void onGetCredential(Context context, ct8 ct8Var, CancellationSignal cancellationSignal, Executor executor, j43 j43Var);

    void onGetCredential(Context context, yy4 yy4Var, CancellationSignal cancellationSignal, Executor executor, j43 j43Var);

    void onPrepareCredential(yy4 yy4Var, CancellationSignal cancellationSignal, Executor executor, j43 j43Var);
}
