// default package

import android.os.Handler;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class reb {
    public static final ArrayList b = new ArrayList(50);
    public final Handler a;

    public reb(Handler handler) {
        this.a = handler;
    }

    public static qeb e() {
        qeb qebVar;
        ArrayList arrayList = b;
        synchronized (arrayList) {
            qebVar = arrayList.isEmpty() ? new qeb() : (qeb) arrayList.remove(arrayList.size() - 1);
        }
        return qebVar;
    }

    public final qeb a(int i) {
        qeb e = e();
        e.a = this.a.obtainMessage(i);
        return e;
    }

    public final qeb b(int i, int i2, int i3) {
        qeb e = e();
        e.a = this.a.obtainMessage(i, i2, i3);
        return e;
    }

    public final qeb c(int i, Object obj) {
        qeb e = e();
        e.a = this.a.obtainMessage(i, obj);
        return e;
    }

    public final qeb d(Object obj, int i, int i2, int i3) {
        qeb e = e();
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
        d7i.f(i != 0);
        this.a.removeMessages(i);
    }

    public final void j(int i) {
        this.a.sendEmptyMessage(i);
    }

    public final void k(int i, int i2) {
        this.a.sendEmptyMessageDelayed(i, i2);
    }
}
