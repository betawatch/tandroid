// default package

import java.util.concurrent.ConcurrentLinkedQueue;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class kf6 {
    public final zd5 a;
    public boolean c;
    public volatile boolean d;
    public Thread e;
    public final ConcurrentLinkedQueue b = new ConcurrentLinkedQueue();
    public long f = 1;

    public kf6(zd5 zd5Var) {
        this.a = zd5Var;
    }

    public static boolean a() {
        return DictationAsr.P() && lj7.e1().getBoolean("asr_live_captions", false);
    }
}
