// default package

import java.util.concurrent.ConcurrentLinkedQueue;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class me6 {
    public final cd5 a;
    public boolean c;
    public volatile boolean d;
    public Thread e;
    public final ConcurrentLinkedQueue b = new ConcurrentLinkedQueue();
    public long f = 1;

    public me6(cd5 cd5Var) {
        this.a = cd5Var;
    }

    public static boolean a() {
        return DictationAsr.N() && li7.e1().getBoolean("asr_live_captions", false);
    }
}
