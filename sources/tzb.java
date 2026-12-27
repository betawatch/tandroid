// default package

import android.os.Handler;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class tzb {
    public static final ArrayList b = new ArrayList(50);
    public final Handler a;

    public tzb(Handler handler) {
        this.a = handler;
    }

    public static szb e() {
        szb szbVar;
        ArrayList arrayList = b;
        synchronized (arrayList) {
            szbVar = arrayList.isEmpty() ? new szb() : (szb) arrayList.remove(arrayList.size() - 1);
        }
        return szbVar;
    }

    public final szb a(int i) {
        szb e = e();
        e.a = this.a.obtainMessage(i);
        return e;
    }

    public final szb b(int i, int i2, int i3) {
        szb e = e();
        e.a = this.a.obtainMessage(i, i2, i3);
        return e;
    }

    public final szb c(int i, Object obj) {
        szb e = e();
        e.a = this.a.obtainMessage(i, obj);
        return e;
    }

    public final szb d(Object obj, int i, int i2, int i3) {
        szb e = e();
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
        v2h.f(i != 0);
        this.a.removeMessages(i);
    }

    public final void j(int i) {
        this.a.sendEmptyMessage(i);
    }

    public final void k(int i, int i2) {
        this.a.sendEmptyMessageDelayed(i, i2);
    }
}
