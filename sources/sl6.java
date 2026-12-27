// default package

import java.util.concurrent.ConcurrentLinkedQueue;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class sl6 {
    public final rj5 a;
    public boolean c;
    public volatile boolean d;
    public Thread e;
    public final ConcurrentLinkedQueue b = new ConcurrentLinkedQueue();
    public long f = 1;

    public sl6(rj5 rj5Var) {
        this.a = rj5Var;
    }

    public static boolean a() {
        return DictationAsr.a0() && wp7.g1().getBoolean("asr_live_captions", false);
    }
}
