// default package

import java.util.concurrent.ConcurrentLinkedQueue;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ca6 {
    public final aa5 a;
    public boolean c;
    public volatile boolean d;
    public Thread e;
    public final ConcurrentLinkedQueue b = new ConcurrentLinkedQueue();
    public long f = 1;

    public ca6(aa5 aa5Var) {
        this.a = aa5Var;
    }

    public static boolean a() {
        return DictationAsr.Z() && rd7.g1().getBoolean("asr_live_captions", false);
    }
}
