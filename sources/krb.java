// default package

import android.os.Handler;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class krb {
    public static final ArrayList b = new ArrayList(50);
    public final Handler a;

    public krb(Handler handler) {
        this.a = handler;
    }

    public static jrb e() {
        jrb jrbVar;
        ArrayList arrayList = b;
        synchronized (arrayList) {
            jrbVar = arrayList.isEmpty() ? new jrb() : (jrb) arrayList.remove(arrayList.size() - 1);
        }
        return jrbVar;
    }

    public final jrb a(int i) {
        jrb e = e();
        e.a = this.a.obtainMessage(i);
        return e;
    }

    public final jrb b(int i, int i2, int i3) {
        jrb e = e();
        e.a = this.a.obtainMessage(i, i2, i3);
        return e;
    }

    public final jrb c(int i, Object obj) {
        jrb e = e();
        e.a = this.a.obtainMessage(i, obj);
        return e;
    }

    public final jrb d(Object obj, int i, int i2, int i3) {
        jrb e = e();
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
        wyh.f(i != 0);
        this.a.removeMessages(i);
    }

    public final void j(int i) {
        this.a.sendEmptyMessage(i);
    }

    public final void k(int i, int i2) {
        this.a.sendEmptyMessageDelayed(i, i2);
    }
}
