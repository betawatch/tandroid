// default package

import java.util.concurrent.ConcurrentLinkedQueue;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class id6 {
    public final xb5 a;
    public boolean c;
    public volatile boolean d;
    public Thread e;
    public final ConcurrentLinkedQueue b = new ConcurrentLinkedQueue();
    public long f = 1;

    public id6(xb5 xb5Var) {
        this.a = xb5Var;
    }

    public static boolean a() {
        return DictationAsr.N() && qh7.e1().getBoolean("asr_live_captions", false);
    }
}
