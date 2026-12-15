// default package

import java.util.concurrent.ConcurrentLinkedQueue;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class if6 {
    public final xd5 a;
    public boolean c;
    public volatile boolean d;
    public Thread e;
    public final ConcurrentLinkedQueue b = new ConcurrentLinkedQueue();
    public long f = 1;

    public if6(xd5 xd5Var) {
        this.a = xd5Var;
    }

    public static boolean a() {
        return DictationAsr.O() && ij7.e1().getBoolean("asr_live_captions", false);
    }
}
