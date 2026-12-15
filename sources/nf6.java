// default package

import java.util.concurrent.ConcurrentLinkedQueue;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class nf6 {
    public final ce5 a;
    public boolean c;
    public volatile boolean d;
    public Thread e;
    public final ConcurrentLinkedQueue b = new ConcurrentLinkedQueue();
    public long f = 1;

    public nf6(ce5 ce5Var) {
        this.a = ce5Var;
    }

    public static boolean a() {
        return DictationAsr.Q() && oj7.e1().getBoolean("asr_live_captions", false);
    }
}
