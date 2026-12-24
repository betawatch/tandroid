// default package

import java.util.concurrent.ConcurrentLinkedQueue;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class am6 {
    public final ck5 a;
    public boolean c;
    public volatile boolean d;
    public Thread e;
    public final ConcurrentLinkedQueue b = new ConcurrentLinkedQueue();
    public long f = 1;

    public am6(ck5 ck5Var) {
        this.a = ck5Var;
    }

    public static boolean a() {
        return DictationAsr.a0() && pq7.f1().getBoolean("asr_live_captions", false);
    }
}
