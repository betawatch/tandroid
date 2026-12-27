// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.Surface;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class jv2 implements j1f, k95 {
    public final Object a;
    public final Object b;
    public Object c;

    public jv2(byte b) {
        switch (b) {
            case 1:
                this.b = new AtomicInteger(0);
                this.c = new AtomicBoolean(false);
                this.a = new lq4((byte) 13);
                break;
            case 2:
            default:
                this.a = new Paint(2);
                this.b = new gua(Shader.TileMode.REPEAT);
                this.c = new float[4];
                break;
            case 3:
                this.a = new Paint(2);
                this.b = new Paint();
                this.c = new Paint(2);
                break;
        }
    }

    @Override // k95
    public final void M0() {
        ((qie) this.a).f(new lj3(this, (byte) 3), true);
    }

    public final Task a(final Executor executor, final Callable callable, final CancellationToken cancellationToken) {
        t2h.k(((AtomicInteger) this.b).get() > 0);
        if (cancellationToken.isCancellationRequested()) {
            return Tasks.forCanceled();
        }
        final CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource(cancellationTokenSource.getToken());
        ((lq4) this.a).J(new Runnable() { // from class: adh
            @Override // java.lang.Runnable
            public final void run() {
                Callable callable2 = callable;
                TaskCompletionSource taskCompletionSource2 = taskCompletionSource;
                jv2 jv2Var = jv2.this;
                AtomicBoolean atomicBoolean = (AtomicBoolean) jv2Var.c;
                CancellationToken cancellationToken2 = cancellationToken;
                boolean isCancellationRequested = cancellationToken2.isCancellationRequested();
                CancellationTokenSource cancellationTokenSource2 = cancellationTokenSource;
                try {
                    if (isCancellationRequested) {
                        cancellationTokenSource2.cancel();
                        return;
                    }
                    try {
                        if (!atomicBoolean.get()) {
                            jv2Var.h();
                            atomicBoolean.set(true);
                        }
                        if (cancellationToken2.isCancellationRequested()) {
                            cancellationTokenSource2.cancel();
                            return;
                        }
                        Object call = callable2.call();
                        if (cancellationToken2.isCancellationRequested()) {
                            cancellationTokenSource2.cancel();
                        } else {
                            taskCompletionSource2.setResult(call);
                        }
                    } catch (RuntimeException e) {
                        throw new ot7("Internal error has occurred when executing ML Kit tasks", e);
                    }
                } catch (Exception e2) {
                    if (cancellationToken2.isCancellationRequested()) {
                        cancellationTokenSource2.cancel();
                    } else {
                        taskCompletionSource2.setException(e2);
                    }
                }
            }
        }, new Executor() { // from class: hah
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                try {
                    executor.execute(runnable);
                } catch (RuntimeException e) {
                    if (cancellationToken.isCancellationRequested()) {
                        cancellationTokenSource.cancel();
                    } else {
                        taskCompletionSource.setException(e);
                    }
                    throw e;
                }
            }
        });
        return taskCompletionSource.getTask();
    }

    public final void b(Canvas canvas, Bitmap bitmap, x0f x0fVar) {
        Paint paint = (Paint) this.c;
        paint.setShader(null);
        paint.setColor(-16777216);
        paint.setAlpha(x0fVar.a);
        RectF rectF = x0fVar.b;
        float f = x0fVar.e;
        float width = bitmap.getWidth() * f;
        float height = bitmap.getHeight() * f;
        int floor = (int) Math.floor((rectF.left - x0fVar.f) / width);
        int ceil = (int) Math.ceil((rectF.right - x0fVar.f) / width);
        int ceil2 = (int) Math.ceil((rectF.bottom - x0fVar.g) / height);
        for (int floor2 = (int) Math.floor((rectF.top - x0fVar.g) / height); floor2 < ceil2; floor2++) {
            for (int i = floor; i < ceil; i++) {
                canvas.save();
                canvas.translate((i * width) + x0fVar.f, (floor2 * height) + x0fVar.g);
                canvas.scale(f, f);
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
                canvas.restore();
            }
        }
    }

    public final void c(Canvas canvas, x0f x0fVar) {
        int i = x0fVar.a;
        Paint paint = (Paint) this.a;
        if (i >= 255) {
            paint.setXfermode(nv2.a);
            paint.setAlpha(q28.d4);
        } else {
            paint.setXfermode(null);
            paint.setAlpha(x0fVar.a);
        }
        canvas.drawRect(x0fVar.b, paint);
    }

    public void e() {
        synchronized (this.b) {
            lj3 lj3Var = (lj3) this.c;
            if (lj3Var != null) {
                ((qie) this.a).g(lj3Var);
            }
        }
    }

    public Surface f() {
        throw new UnsupportedOperationException();
    }

    public int g() {
        return 0;
    }

    public abstract void h();

    public void i(Bitmap bitmap, i05 i05Var, ay2 ay2Var) {
        throw new UnsupportedOperationException();
    }

    public void j(int i, long j) {
        throw new UnsupportedOperationException();
    }

    public void k(i05 i05Var) {
        throw new UnsupportedOperationException();
    }

    public final void o(lj3 lj3Var) {
        synchronized (this.b) {
            this.c = lj3Var;
        }
    }

    public void p(kw7 kw7Var) {
        throw new UnsupportedOperationException();
    }

    public abstract void q(gi3 gi3Var);

    public final boolean r(Bitmap bitmap, x0f x0fVar) {
        gua guaVar = (gua) this.b;
        boolean c = guaVar.c(bitmap);
        guaVar.d.setLocalMatrix(x0fVar.d);
        Matrix matrix = x0fVar.d;
        float[] fArr = (float[]) this.c;
        gua.d(matrix, fArr);
        boolean z = false;
        if (gua.a(fArr[0]) && gua.a(fArr[1])) {
            z = true;
        }
        guaVar.b(z);
        return c;
    }

    public void s() {
        ((qie) this.a).f(new lj3(this, (byte) 1), true);
    }

    public final void t(Executor executor) {
        t2h.k(((AtomicInteger) this.b).get() > 0);
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        ((lq4) this.a).J(new y15((Object) this, (Object) taskCompletionSource, (byte) 22), executor);
        taskCompletionSource.getTask();
    }

    public void d() {
    }

    public void l() {
    }

    public void m() {
    }

    @Override // k95
    public void M(n95 n95Var) {
    }

    public void n(i05 i05Var, boolean z) {
    }

    public jv2(qie qieVar) {
        this.a = qieVar;
        this.b = new Object();
    }
}
