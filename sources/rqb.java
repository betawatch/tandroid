// default package

import android.os.Handler;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class rqb {
    public static final ArrayList b = new ArrayList(50);
    public final Handler a;

    public rqb(Handler handler) {
        this.a = handler;
    }

    public static qqb d() {
        qqb qqbVar;
        ArrayList arrayList = b;
        synchronized (arrayList) {
            qqbVar = arrayList.isEmpty() ? new qqb() : (qqb) arrayList.remove(arrayList.size() - 1);
        }
        return qqbVar;
    }

    public final qqb a(int i) {
        qqb d = d();
        d.a = this.a.obtainMessage(i);
        return d;
    }

    public final qqb b(int i, int i2, int i3) {
        qqb d = d();
        d.a = this.a.obtainMessage(i, i2, i3);
        return d;
    }

    public final qqb c(int i, Object obj) {
        qqb d = d();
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
        a7f.f(i != 0);
        this.a.removeMessages(i);
    }

    public final void h(int i) {
        this.a.sendEmptyMessage(i);
    }
}
