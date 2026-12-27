// default package

import java.util.concurrent.ConcurrentLinkedQueue;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ul6 {
    public final tj5 a;
    public boolean c;
    public volatile boolean d;
    public Thread e;
    public final ConcurrentLinkedQueue b = new ConcurrentLinkedQueue();
    public long f = 1;

    public ul6(tj5 tj5Var) {
        this.a = tj5Var;
    }

    public static boolean a() {
        return DictationAsr.a0() && kq7.g1().getBoolean("asr_live_captions", false);
    }
}
