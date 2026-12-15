// default package

import java.util.concurrent.ConcurrentLinkedQueue;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class lf6 {
    public final ae5 a;
    public boolean c;
    public volatile boolean d;
    public Thread e;
    public final ConcurrentLinkedQueue b = new ConcurrentLinkedQueue();
    public long f = 1;

    public lf6(ae5 ae5Var) {
        this.a = ae5Var;
    }

    public static boolean a() {
        return DictationAsr.Q() && mj7.e1().getBoolean("asr_live_captions", false);
    }
}
