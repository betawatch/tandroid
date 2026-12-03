// default package

import android.os.Handler;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class smb {
    public static final ArrayList b = new ArrayList(50);
    public final Handler a;

    public smb(Handler handler) {
        this.a = handler;
    }

    public static rmb d() {
        rmb rmbVar;
        ArrayList arrayList = b;
        synchronized (arrayList) {
            rmbVar = arrayList.isEmpty() ? new rmb() : (rmb) arrayList.remove(arrayList.size() - 1);
        }
        return rmbVar;
    }

    public final rmb a(int i) {
        rmb d = d();
        d.a = this.a.obtainMessage(i);
        return d;
    }

    public final rmb b(int i, int i2, int i3) {
        rmb d = d();
        d.a = this.a.obtainMessage(i, i2, i3);
        return d;
    }

    public final rmb c(int i, Object obj) {
        rmb d = d();
        d.a = this.a.obtainMessage(i, obj);
        return d;
    }

    public final void e(Runnable runnable) {
        this.a.post(runnable);
    }

    public final void f() {
        this.a.removeCallbacksAndMessages(null);
    }

    public final void g(int i) {
        v2f.f(i != 0);
        this.a.removeMessages(i);
    }

    public final void h(int i) {
        this.a.sendEmptyMessage(i);
    }
}
