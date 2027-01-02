// default package

import android.icu.util.ULocale;
import android.media.MediaCodec;
import android.os.Build;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract /* synthetic */ class b3 {
    public static /* synthetic */ ULocale a(String str) {
        return new ULocale(str);
    }

    public static /* synthetic */ MediaCodec.CryptoInfo.Pattern b() {
        return new MediaCodec.CryptoInfo.Pattern(0, 0);
    }

    public static void c(re3 re3Var) {
        if ((Build.VERSION.SDK_INT <= 23 || re3Var != ForkJoinPool.commonPool()) && !re3Var.a.isTerminated()) {
            re3Var.shutdown();
            throw null;
        }
    }

    public static /* synthetic */ void d(np3 np3Var) {
        boolean isTerminated;
        if ((Build.VERSION.SDK_INT <= 23 || np3Var != ForkJoinPool.commonPool()) && !(isTerminated = np3Var.isTerminated())) {
            np3Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = np3Var.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        np3Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static /* synthetic */ void e(kh7 kh7Var) {
        boolean isTerminated;
        if ((Build.VERSION.SDK_INT <= 23 || kh7Var != ForkJoinPool.commonPool()) && !(isTerminated = kh7Var.isTerminated())) {
            kh7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = kh7Var.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        kh7Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void f(yh7 yh7Var) {
        boolean isTerminated;
        ExecutorService executorService = yh7Var.a;
        if ((Build.VERSION.SDK_INT <= 23 || yh7Var != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            yh7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        yh7Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void g(bi7 bi7Var) {
        boolean isTerminated;
        ExecutorService executorService = bi7Var.a;
        if ((Build.VERSION.SDK_INT <= 23 || bi7Var != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            bi7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        bi7Var.shutdownNow();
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

    public static void i(lpi lpiVar) {
        boolean isTerminated;
        ExecutorService executorService = lpiVar.a;
        if ((Build.VERSION.SDK_INT <= 23 || lpiVar != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            lpiVar.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        lpiVar.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void j(ypi ypiVar) {
        boolean isTerminated;
        ExecutorService executorService = ypiVar.a;
        if ((Build.VERSION.SDK_INT <= 23 || ypiVar != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            ypiVar.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        ypiVar.shutdownNow();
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
