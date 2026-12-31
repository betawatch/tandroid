// default package

import android.icu.util.ULocale;
import android.media.MediaCodec;
import android.os.Build;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract /* synthetic */ class b3 {
    public static /* synthetic */ ULocale a(String str) {
        return new ULocale(str);
    }

    public static /* synthetic */ MediaCodec.CryptoInfo.Pattern b() {
        return new MediaCodec.CryptoInfo.Pattern(0, 0);
    }

    public static void c(vf3 vf3Var) {
        if ((Build.VERSION.SDK_INT <= 23 || vf3Var != ForkJoinPool.commonPool()) && !vf3Var.a.isTerminated()) {
            vf3Var.shutdown();
            throw null;
        }
    }

    public static /* synthetic */ void d(wq3 wq3Var) {
        boolean isTerminated;
        if ((Build.VERSION.SDK_INT <= 23 || wq3Var != ForkJoinPool.commonPool()) && !(isTerminated = wq3Var.isTerminated())) {
            wq3Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = wq3Var.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        wq3Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static /* synthetic */ void e(zj7 zj7Var) {
        boolean isTerminated;
        if ((Build.VERSION.SDK_INT <= 23 || zj7Var != ForkJoinPool.commonPool()) && !(isTerminated = zj7Var.isTerminated())) {
            zj7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = zj7Var.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        zj7Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void f(nk7 nk7Var) {
        boolean isTerminated;
        ExecutorService executorService = nk7Var.a;
        if ((Build.VERSION.SDK_INT <= 23 || nk7Var != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            nk7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        nk7Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void g(qk7 qk7Var) {
        boolean isTerminated;
        ExecutorService executorService = qk7Var.a;
        if ((Build.VERSION.SDK_INT <= 23 || qk7Var != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            qk7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        qk7Var.shutdownNow();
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

    public static void i(spi spiVar) {
        boolean isTerminated;
        ExecutorService executorService = spiVar.a;
        if ((Build.VERSION.SDK_INT <= 23 || spiVar != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            spiVar.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        spiVar.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void j(fqi fqiVar) {
        boolean isTerminated;
        ExecutorService executorService = fqiVar.a;
        if ((Build.VERSION.SDK_INT <= 23 || fqiVar != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            fqiVar.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        fqiVar.shutdownNow();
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
