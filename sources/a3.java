// default package

import android.icu.util.ULocale;
import android.media.MediaCodec;
import android.os.Build;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class a3 {
    public static /* synthetic */ ULocale a(String str) {
        return new ULocale(str);
    }

    public static /* synthetic */ MediaCodec.CryptoInfo.Pattern b() {
        return new MediaCodec.CryptoInfo.Pattern(0, 0);
    }

    public static void c(lg3 lg3Var) {
        if ((Build.VERSION.SDK_INT <= 23 || lg3Var != ForkJoinPool.commonPool()) && !lg3Var.a.isTerminated()) {
            lg3Var.shutdown();
            throw null;
        }
    }

    public static /* synthetic */ void d(gr3 gr3Var) {
        boolean isTerminated;
        if ((Build.VERSION.SDK_INT <= 23 || gr3Var != ForkJoinPool.commonPool()) && !(isTerminated = gr3Var.isTerminated())) {
            gr3Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = gr3Var.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        gr3Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static /* synthetic */ void e(om7 om7Var) {
        boolean isTerminated;
        if ((Build.VERSION.SDK_INT <= 23 || om7Var != ForkJoinPool.commonPool()) && !(isTerminated = om7Var.isTerminated())) {
            om7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = om7Var.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        om7Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void f(cn7 cn7Var) {
        boolean isTerminated;
        ExecutorService executorService = cn7Var.a;
        if ((Build.VERSION.SDK_INT <= 23 || cn7Var != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            cn7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        cn7Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void g(fn7 fn7Var) {
        boolean isTerminated;
        ExecutorService executorService = fn7Var.a;
        if ((Build.VERSION.SDK_INT <= 23 || fn7Var != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            fn7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        fn7Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static /* synthetic */ void h(ExecutorService executorService) {
        boolean isTerminated;
        if ((Build.VERSION.SDK_INT <= 23 || executorService != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            executorService.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        executorService.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void i(iqf iqfVar) {
        boolean isTerminated;
        ExecutorService executorService = iqfVar.a;
        if ((Build.VERSION.SDK_INT <= 23 || iqfVar != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            iqfVar.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        iqfVar.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void j(vqf vqfVar) {
        boolean isTerminated;
        ExecutorService executorService = vqfVar.a;
        if ((Build.VERSION.SDK_INT <= 23 || vqfVar != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            vqfVar.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        vqfVar.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static /* synthetic */ void k(ExecutorService executorService) {
        boolean isTerminated;
        if ((Build.VERSION.SDK_INT <= 23 || executorService != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            executorService.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        executorService.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
