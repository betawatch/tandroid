// default package

import android.os.Handler;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class fzb {
    public static final ArrayList b = new ArrayList(50);
    public final Handler a;

    public fzb(Handler handler) {
        this.a = handler;
    }

    public static ezb e() {
        ezb ezbVar;
        ArrayList arrayList = b;
        synchronized (arrayList) {
            ezbVar = arrayList.isEmpty() ? new ezb() : (ezb) arrayList.remove(arrayList.size() - 1);
        }
        return ezbVar;
    }

    public final ezb a(int i) {
        ezb e = e();
        e.a = this.a.obtainMessage(i);
        return e;
    }

    public final ezb b(int i, int i2, int i3) {
        ezb e = e();
        e.a = this.a.obtainMessage(i, i2, i3);
        return e;
    }

    public final ezb c(int i, Object obj) {
        ezb e = e();
        e.a = this.a.obtainMessage(i, obj);
        return e;
    }

    public final ezb d(Object obj, int i, int i2, int i3) {
        ezb e = e();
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
        nif.f(i != 0);
        this.a.removeMessages(i);
    }

    public final void j(int i) {
        this.a.sendEmptyMessage(i);
    }

    public final void k(int i, int i2) {
        this.a.sendEmptyMessageDelayed(i, i2);
    }
}
