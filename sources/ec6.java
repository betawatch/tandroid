// default package

import java.util.concurrent.ConcurrentLinkedQueue;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ec6 {
    public final wb5 a;
    public boolean c;
    public volatile boolean d;
    public Thread e;
    public final ConcurrentLinkedQueue b = new ConcurrentLinkedQueue();
    public long f = 1;

    public ec6(wb5 wb5Var) {
        this.a = wb5Var;
    }

    public static boolean a() {
        return DictationAsr.a0() && gg7.g1().getBoolean("asr_live_captions", false);
    }
}
