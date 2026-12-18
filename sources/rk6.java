// default package

import java.util.concurrent.ConcurrentLinkedQueue;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class rk6 {
    public final vi5 a;
    public boolean c;
    public volatile boolean d;
    public Thread e;
    public final ConcurrentLinkedQueue b = new ConcurrentLinkedQueue();
    public long f = 1;

    public rk6(vi5 vi5Var) {
        this.a = vi5Var;
    }

    public static boolean a() {
        return DictationAsr.Q() && ep7.e1().getBoolean("asr_live_captions", false);
    }
}
