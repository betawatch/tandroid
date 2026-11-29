// default package

import android.icu.util.ULocale;
import android.media.MediaCodec;
import android.os.Build;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class a3 {
    public static /* synthetic */ ULocale a(String str) {
        return new ULocale(str);
    }

    public static /* synthetic */ MediaCodec.CryptoInfo.Pattern b() {
        return new MediaCodec.CryptoInfo.Pattern(0, 0);
    }

    public static void c(kf3 kf3Var) {
        if ((Build.VERSION.SDK_INT <= 23 || kf3Var != ForkJoinPool.commonPool()) && !kf3Var.a.isTerminated()) {
            kf3Var.shutdown();
            throw null;
        }
    }

    public static /* synthetic */ void d(dq3 dq3Var) {
        boolean isTerminated;
        if ((Build.VERSION.SDK_INT <= 23 || dq3Var != ForkJoinPool.commonPool()) && !(isTerminated = dq3Var.isTerminated())) {
            dq3Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = dq3Var.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        dq3Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static /* synthetic */ void e(pi7 pi7Var) {
        boolean isTerminated;
        if ((Build.VERSION.SDK_INT <= 23 || pi7Var != ForkJoinPool.commonPool()) && !(isTerminated = pi7Var.isTerminated())) {
            pi7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = pi7Var.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        pi7Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void f(ej7 ej7Var) {
        boolean isTerminated;
        ExecutorService executorService = ej7Var.a;
        if ((Build.VERSION.SDK_INT <= 23 || ej7Var != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            ej7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        ej7Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void g(hj7 hj7Var) {
        boolean isTerminated;
        ExecutorService executorService = hj7Var.a;
        if ((Build.VERSION.SDK_INT <= 23 || hj7Var != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            hj7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        hj7Var.shutdownNow();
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

    public static void i(mkf mkfVar) {
        boolean isTerminated;
        ExecutorService executorService = mkfVar.a;
        if ((Build.VERSION.SDK_INT <= 23 || mkfVar != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            mkfVar.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        mkfVar.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void j(zkf zkfVar) {
        boolean isTerminated;
        ExecutorService executorService = zkfVar.a;
        if ((Build.VERSION.SDK_INT <= 23 || zkfVar != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            zkfVar.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        zkfVar.shutdownNow();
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
