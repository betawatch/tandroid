// default package

import android.content.Context;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class fw4 extends v13 {
    public final Context e;
    public l13 f;
    public Executor g;
    public CancellationSignal h;
    public final v03 i;

    public fw4(Context context) {
        context.getClass();
        this.e = context;
        this.i = new v03(this, new Handler(Looper.getMainLooper()), (byte) 4);
    }
}
