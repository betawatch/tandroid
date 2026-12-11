// default package

import android.os.Handler;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class gpb {
    public static final ArrayList b = new ArrayList(50);
    public final Handler a;

    public gpb(Handler handler) {
        this.a = handler;
    }

    public static fpb d() {
        fpb fpbVar;
        ArrayList arrayList = b;
        synchronized (arrayList) {
            fpbVar = arrayList.isEmpty() ? new fpb() : (fpb) arrayList.remove(arrayList.size() - 1);
        }
        return fpbVar;
    }

    public final fpb a(int i) {
        fpb d = d();
        d.a = this.a.obtainMessage(i);
        return d;
    }

    public final fpb b(int i, int i2, int i3) {
        fpb d = d();
        d.a = this.a.obtainMessage(i, i2, i3);
        return d;
    }

    public final fpb c(int i, Object obj) {
        fpb d = d();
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
        g5f.f(i != 0);
        this.a.removeMessages(i);
    }

    public final void h(int i) {
        this.a.sendEmptyMessage(i);
    }
}
