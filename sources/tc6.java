// default package

import java.util.concurrent.ConcurrentLinkedQueue;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class tc6 {
    public final ib5 a;
    public boolean c;
    public volatile boolean d;
    public Thread e;
    public final ConcurrentLinkedQueue b = new ConcurrentLinkedQueue();
    public long f = 1;

    public tc6(ib5 ib5Var) {
        this.a = ib5Var;
    }

    public static boolean a() {
        return DictationAsr.J() && zg7.e1().getBoolean("asr_live_captions", false);
    }
}
