// default package

import android.os.Handler;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class erb {
    public static final ArrayList b = new ArrayList(50);
    public final Handler a;

    public erb(Handler handler) {
        this.a = handler;
    }

    public static drb d() {
        drb drbVar;
        ArrayList arrayList = b;
        synchronized (arrayList) {
            drbVar = arrayList.isEmpty() ? new drb() : (drb) arrayList.remove(arrayList.size() - 1);
        }
        return drbVar;
    }

    public final drb a(int i) {
        drb d = d();
        d.a = this.a.obtainMessage(i);
        return d;
    }

    public final drb b(int i, int i2, int i3) {
        drb d = d();
        d.a = this.a.obtainMessage(i, i2, i3);
        return d;
    }

    public final drb c(int i, Object obj) {
        drb d = d();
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
        o7f.f(i != 0);
        this.a.removeMessages(i);
    }

    public final void h(int i) {
        this.a.sendEmptyMessage(i);
    }
}
