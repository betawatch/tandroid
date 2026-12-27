// default package

import android.os.Handler;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class a1c {
    public static final ArrayList b = new ArrayList(50);
    public final Handler a;

    public a1c(Handler handler) {
        this.a = handler;
    }

    public static z0c e() {
        z0c z0cVar;
        ArrayList arrayList = b;
        synchronized (arrayList) {
            z0cVar = arrayList.isEmpty() ? new z0c() : (z0c) arrayList.remove(arrayList.size() - 1);
        }
        return z0cVar;
    }

    public final z0c a(int i) {
        z0c e = e();
        e.a = this.a.obtainMessage(i);
        return e;
    }

    public final z0c b(int i, int i2, int i3) {
        z0c e = e();
        e.a = this.a.obtainMessage(i, i2, i3);
        return e;
    }

    public final z0c c(int i, Object obj) {
        z0c e = e();
        e.a = this.a.obtainMessage(i, obj);
        return e;
    }

    public final z0c d(Object obj, int i, int i2, int i3) {
        z0c e = e();
        e.a = this.a.obtainMessage(i, i2, i3, obj);
        return e;
    }

    public final void f(Runnable runnable) {
        this.a.post(runnable);
    }

    public final void g(Runnable runnable, long j) {
        this.a.postDelayed(runnable, j);
    }

    public final void h() {
        this.a.removeCallbacksAndMessages(null);
    }

    public final void i(int i) {
        i4h.f(i != 0);
        this.a.removeMessages(i);
    }

    public final void j(int i) {
        this.a.sendEmptyMessage(i);
    }

    public final void k(int i, int i2) {
        this.a.sendEmptyMessageDelayed(i, i2);
    }
}
