// default package

import android.content.Context;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public interface p13 {
    boolean isAvailableOnDevice();

    void onCreateCredential(Context context, h03 h03Var, CancellationSignal cancellationSignal, Executor executor, l13 l13Var);

    void onGetCredential(Context context, jo8 jo8Var, CancellationSignal cancellationSignal, Executor executor, l13 l13Var);

    void onGetCredential(Context context, jw4 jw4Var, CancellationSignal cancellationSignal, Executor executor, l13 l13Var);

    void onPrepareCredential(jw4 jw4Var, CancellationSignal cancellationSignal, Executor executor, l13 l13Var);
}
