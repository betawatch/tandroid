// default package

import java.util.concurrent.ConcurrentLinkedQueue;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class of6 {
    public final oe5 a;
    public boolean c;
    public volatile boolean d;
    public Thread e;
    public final ConcurrentLinkedQueue b = new ConcurrentLinkedQueue();
    public long f = 1;

    public of6(oe5 oe5Var) {
        this.a = oe5Var;
    }

    public static boolean a() {
        return DictationAsr.a0() && gj7.g1().getBoolean("asr_live_captions", false);
    }
}
