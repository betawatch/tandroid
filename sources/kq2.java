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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class kq2 implements v4g, u05 {
    public final Object a;
    public final Object b;
    public Object c;

    public kq2(byte b) {
        switch (b) {
            case 1:
                this.b = new AtomicInteger(0);
                this.c = new AtomicBoolean(false);
                this.a = new mi4((byte) 18);
                break;
            case 2:
            default:
                this.a = new Paint(2);
                this.b = new sba(Shader.TileMode.REPEAT);
                this.c = new float[4];
                break;
            case 3:
                this.a = new Paint(2);
                this.b = new Paint();
                this.c = new Paint(2);
                break;
        }
    }

    @Override // u05
    public final void N() {
        ((pmf) this.a).f(new xd3(this, (byte) 3), true);
    }

    public final Task a(final Executor executor, Callable callable, final CancellationToken cancellationToken) {
        c7i.k(((AtomicInteger) this.b).get() > 0);
        if (cancellationToken.isCancellationRequested()) {
            return Tasks.forCanceled();
        }
        final CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource(cancellationTokenSource.getToken());
        ((mi4) this.a).r0(new o27(this, cancellationToken, cancellationTokenSource, callable, taskCompletionSource), new Executor() { // from class: fdi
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

    public final void b(Canvas canvas, Bitmap bitmap, i4g i4gVar) {
        Paint paint = (Paint) this.c;
        paint.setShader(null);
        paint.setColor(-16777216);
        paint.setAlpha(i4gVar.a);
        RectF rectF = i4gVar.b;
        float f = i4gVar.e;
        float width = bitmap.getWidth() * f;
        float height = bitmap.getHeight() * f;
        int floor = (int) Math.floor((rectF.left - i4gVar.f) / width);
        int ceil = (int) Math.ceil((rectF.right - i4gVar.f) / width);
        int ceil2 = (int) Math.ceil((rectF.bottom - i4gVar.g) / height);
        for (int floor2 = (int) Math.floor((rectF.top - i4gVar.g) / height); floor2 < ceil2; floor2++) {
            for (int i = floor; i < ceil; i++) {
                canvas.save();
                canvas.translate((i * width) + i4gVar.f, (floor2 * height) + i4gVar.g);
                canvas.scale(f, f);
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
                canvas.restore();
            }
        }
    }

    public final void c(Canvas canvas, i4g i4gVar) {
        int i = i4gVar.a;
        Paint paint = (Paint) this.a;
        if (i >= 255) {
            paint.setXfermode(oq2.a);
            paint.setAlpha(jq7.d4);
        } else {
            paint.setXfermode(null);
            paint.setAlpha(i4gVar.a);
        }
        canvas.drawRect(i4gVar.b, paint);
    }

    public void e() {
        synchronized (this.b) {
            xd3 xd3Var = (xd3) this.c;
            if (xd3Var != null) {
                ((pmf) this.a).g(xd3Var);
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

    public void i(Bitmap bitmap, as4 as4Var, ys2 ys2Var) {
        throw new UnsupportedOperationException();
    }

    public void k(int i, long j) {
        throw new UnsupportedOperationException();
    }

    public void l(as4 as4Var) {
        throw new UnsupportedOperationException();
    }

    public final void p(xd3 xd3Var) {
        synchronized (this.b) {
            this.c = xd3Var;
        }
    }

    public void q(fk7 fk7Var) {
        throw new UnsupportedOperationException();
    }

    public abstract void r(sc3 sc3Var);

    public final boolean s(Bitmap bitmap, i4g i4gVar) {
        sba sbaVar = (sba) this.b;
        boolean c = sbaVar.c(bitmap);
        sbaVar.d.setLocalMatrix(i4gVar.d);
        Matrix matrix = i4gVar.d;
        float[] fArr = (float[]) this.c;
        sba.d(matrix, fArr);
        boolean z = false;
        if (sba.a(fArr[0]) && sba.a(fArr[1])) {
            z = true;
        }
        sbaVar.b(z);
        return c;
    }

    public void t() {
        ((pmf) this.a).f(new xd3(this, (byte) 1), true);
    }

    public final void u(Executor executor) {
        c7i.k(((AtomicInteger) this.b).get() > 0);
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        ((mi4) this.a).r0(new qt4((Object) this, (Object) taskCompletionSource, (byte) 22), executor);
        taskCompletionSource.getTask();
    }

    public void d() {
    }

    public void m() {
    }

    public void n() {
    }

    public void y(x05 x05Var) {
    }

    public void o(as4 as4Var, boolean z) {
    }

    public kq2(pmf pmfVar) {
        this.a = pmfVar;
        this.b = new Object();
    }
}
