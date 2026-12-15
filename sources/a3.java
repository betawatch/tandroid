// default package

import android.icu.util.ULocale;
import android.media.MediaCodec;
import android.os.Build;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class a3 {
    public static /* synthetic */ ULocale a(String str) {
        return new ULocale(str);
    }

    public static /* synthetic */ MediaCodec.CryptoInfo.Pattern b() {
        return new MediaCodec.CryptoInfo.Pattern(0, 0);
    }

    public static void c(wg3 wg3Var) {
        if ((Build.VERSION.SDK_INT <= 23 || wg3Var != ForkJoinPool.commonPool()) && !wg3Var.a.isTerminated()) {
            wg3Var.shutdown();
            throw null;
        }
    }

    public static /* synthetic */ void d(vr3 vr3Var) {
        boolean isTerminated;
        if ((Build.VERSION.SDK_INT <= 23 || vr3Var != ForkJoinPool.commonPool()) && !(isTerminated = vr3Var.isTerminated())) {
            vr3Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = vr3Var.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        vr3Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static /* synthetic */ void e(bn7 bn7Var) {
        boolean isTerminated;
        if ((Build.VERSION.SDK_INT <= 23 || bn7Var != ForkJoinPool.commonPool()) && !(isTerminated = bn7Var.isTerminated())) {
            bn7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = bn7Var.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        bn7Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void f(pn7 pn7Var) {
        boolean isTerminated;
        ExecutorService executorService = pn7Var.a;
        if ((Build.VERSION.SDK_INT <= 23 || pn7Var != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            pn7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        pn7Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void g(sn7 sn7Var) {
        boolean isTerminated;
        ExecutorService executorService = sn7Var.a;
        if ((Build.VERSION.SDK_INT <= 23 || sn7Var != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            sn7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        sn7Var.shutdownNow();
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

    public static void i(dsf dsfVar) {
        boolean isTerminated;
        ExecutorService executorService = dsfVar.a;
        if ((Build.VERSION.SDK_INT <= 23 || dsfVar != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            dsfVar.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        dsfVar.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void j(qsf qsfVar) {
        boolean isTerminated;
        ExecutorService executorService = qsfVar.a;
        if ((Build.VERSION.SDK_INT <= 23 || qsfVar != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            qsfVar.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        qsfVar.shutdownNow();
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
