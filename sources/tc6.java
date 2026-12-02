// default package

import java.util.concurrent.ConcurrentLinkedQueue;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
