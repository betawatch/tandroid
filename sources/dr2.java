// default package

import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class dr2 {
    public static Handler a(Looper looper) {
        return Handler.createAsync(looper);
    }
}
