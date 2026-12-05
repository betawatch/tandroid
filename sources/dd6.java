// default package

import java.util.concurrent.ConcurrentLinkedQueue;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class dd6 {
    public final rb5 a;
    public boolean c;
    public volatile boolean d;
    public Thread e;
    public final ConcurrentLinkedQueue b = new ConcurrentLinkedQueue();
    public long f = 1;

    public dd6(rb5 rb5Var) {
        this.a = rb5Var;
    }

    public static boolean a() {
        return DictationAsr.N() && kh7.e1().getBoolean("asr_live_captions", false);
    }
}
