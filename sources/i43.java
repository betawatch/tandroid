// default package

import android.content.Context;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public interface i43 {
    boolean isAvailableOnDevice();

    void onCreateCredential(Context context, y23 y23Var, CancellationSignal cancellationSignal, Executor executor, e43 e43Var);

    void onGetCredential(Context context, jy4 jy4Var, CancellationSignal cancellationSignal, Executor executor, e43 e43Var);

    void onGetCredential(Context context, mr8 mr8Var, CancellationSignal cancellationSignal, Executor executor, e43 e43Var);

    void onPrepareCredential(jy4 jy4Var, CancellationSignal cancellationSignal, Executor executor, e43 e43Var);
}
