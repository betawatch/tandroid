// default package

import java.util.concurrent.ConcurrentLinkedQueue;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class uc6 {
    public final jb5 a;
    public boolean c;
    public volatile boolean d;
    public Thread e;
    public final ConcurrentLinkedQueue b = new ConcurrentLinkedQueue();
    public long f = 1;

    public uc6(jb5 jb5Var) {
        this.a = jb5Var;
    }

    public static boolean a() {
        return DictationAsr.K() && ah7.e1().getBoolean("asr_live_captions", false);
    }
}
