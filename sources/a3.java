// default package

import android.icu.util.ULocale;
import android.media.MediaCodec;
import android.os.Build;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class a3 {
    public static /* synthetic */ ULocale a(String str) {
        return new ULocale(str);
    }

    public static /* synthetic */ MediaCodec.CryptoInfo.Pattern b() {
        return new MediaCodec.CryptoInfo.Pattern(0, 0);
    }

    public static void c(fk3 fk3Var) {
        if ((Build.VERSION.SDK_INT <= 23 || fk3Var != ForkJoinPool.commonPool()) && !fk3Var.a.isTerminated()) {
            fk3Var.shutdown();
            throw null;
        }
    }

    public static /* synthetic */ void d(lv3 lv3Var) {
        boolean isTerminated;
        if ((Build.VERSION.SDK_INT <= 23 || lv3Var != ForkJoinPool.commonPool()) && !(isTerminated = lv3Var.isTerminated())) {
            lv3Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = lv3Var.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        lv3Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static /* synthetic */ void e(pt7 pt7Var) {
        boolean isTerminated;
        if ((Build.VERSION.SDK_INT <= 23 || pt7Var != ForkJoinPool.commonPool()) && !(isTerminated = pt7Var.isTerminated())) {
            pt7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = pt7Var.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        pt7Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void f(du7 du7Var) {
        boolean isTerminated;
        ExecutorService executorService = du7Var.a;
        if ((Build.VERSION.SDK_INT <= 23 || du7Var != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            du7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        du7Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void g(gu7 gu7Var) {
        boolean isTerminated;
        ExecutorService executorService = gu7Var.a;
        if ((Build.VERSION.SDK_INT <= 23 || gu7Var != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            gu7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        gu7Var.shutdownNow();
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

    public static void i(qmh qmhVar) {
        boolean isTerminated;
        ExecutorService executorService = qmhVar.a;
        if ((Build.VERSION.SDK_INT <= 23 || qmhVar != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            qmhVar.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        qmhVar.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void j(dnh dnhVar) {
        boolean isTerminated;
        ExecutorService executorService = dnhVar.a;
        if ((Build.VERSION.SDK_INT <= 23 || dnhVar != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            dnhVar.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        dnhVar.shutdownNow();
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
