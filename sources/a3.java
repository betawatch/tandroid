// default package

import android.icu.util.ULocale;
import android.media.MediaCodec;
import android.os.Build;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class a3 {
    public static /* synthetic */ ULocale a(String str) {
        return new ULocale(str);
    }

    public static /* synthetic */ MediaCodec.CryptoInfo.Pattern b() {
        return new MediaCodec.CryptoInfo.Pattern(0, 0);
    }

    public static void c(ag3 ag3Var) {
        if ((Build.VERSION.SDK_INT <= 23 || ag3Var != ForkJoinPool.commonPool()) && !ag3Var.a.isTerminated()) {
            ag3Var.shutdown();
            throw null;
        }
    }

    public static /* synthetic */ void d(xq3 xq3Var) {
        boolean isTerminated;
        if ((Build.VERSION.SDK_INT <= 23 || xq3Var != ForkJoinPool.commonPool()) && !(isTerminated = xq3Var.isTerminated())) {
            xq3Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = xq3Var.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        xq3Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static /* synthetic */ void e(qk7 qk7Var) {
        boolean isTerminated;
        if ((Build.VERSION.SDK_INT <= 23 || qk7Var != ForkJoinPool.commonPool()) && !(isTerminated = qk7Var.isTerminated())) {
            qk7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = qk7Var.awaitTermination(1L, TimeUnit.DAYS);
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

    public static void f(el7 el7Var) {
        boolean isTerminated;
        ExecutorService executorService = el7Var.a;
        if ((Build.VERSION.SDK_INT <= 23 || el7Var != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            el7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        el7Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void g(hl7 hl7Var) {
        boolean isTerminated;
        ExecutorService executorService = hl7Var.a;
        if ((Build.VERSION.SDK_INT <= 23 || hl7Var != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            hl7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        hl7Var.shutdownNow();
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

    public static void i(unf unfVar) {
        boolean isTerminated;
        ExecutorService executorService = unfVar.a;
        if ((Build.VERSION.SDK_INT <= 23 || unfVar != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            unfVar.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        unfVar.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void j(hof hofVar) {
        boolean isTerminated;
        ExecutorService executorService = hofVar.a;
        if ((Build.VERSION.SDK_INT <= 23 || hofVar != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            hofVar.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        hofVar.shutdownNow();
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
