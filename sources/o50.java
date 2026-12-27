// default package

import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.utils.twidget.WidgetEngineService;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class o50 implements ThreadFactory {
    public final /* synthetic */ byte a;

    public /* synthetic */ o50(byte b) {
        this.a = b;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread lambda$new$0;
        switch (this.a) {
            case 0:
                return new Thread(runnable, "AudioRecorderFiles");
            case 1:
                return new Thread(runnable, "AudioRecorderOutput");
            case 2:
                ExecutorService executorService = DictationLid.a;
                return new Thread(runnable, "DictationLid");
            case 3:
                return new Thread(runnable, "GramWalletStorage");
            case 4:
                Thread thread = new Thread(runnable, "PrismaHighlight");
                thread.setDaemon(true);
                return thread;
            case 5:
                return new Thread(runnable, "Lottie-" + qj9.R0.getAndIncrement());
            case 6:
                return new Thread(runnable, "LottieLow-" + qj9.S0.getAndIncrement());
            case 7:
                return new Thread(runnable, "RoundVideoFiles");
            case 8:
                return new Thread(runnable, "RoundVideoOutput");
            case 9:
                lambda$new$0 = WalletEngine2.lambda$new$0(runnable);
                return lambda$new$0;
            case 10:
                String str = WidgetEngineService.b;
                Thread thread2 = new Thread(runnable, "widget-engine-destroy");
                thread2.setDaemon(true);
                return thread2;
            default:
                Thread thread3 = new Thread(runnable, "widget-sandbox-io");
                thread3.setDaemon(true);
                return thread3;
        }
    }
}
