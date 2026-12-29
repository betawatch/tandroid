// default package

import java.util.concurrent.ConcurrentLinkedQueue;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class sf6 {
    public final qe5 a;
    public boolean c;
    public volatile boolean d;
    public Thread e;
    public final ConcurrentLinkedQueue b = new ConcurrentLinkedQueue();
    public long f = 1;

    public sf6(qe5 qe5Var) {
        this.a = qe5Var;
    }

    public static boolean a() {
        return DictationAsr.a0() && mk7.g1().getBoolean("asr_live_captions", false);
    }
}
