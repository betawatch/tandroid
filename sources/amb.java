// default package

import android.os.Handler;
import java.util.ArrayList;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class amb {
    public static final ArrayList b = new ArrayList(50);
    public final Handler a;

    public amb(Handler handler) {
        this.a = handler;
    }

    public static zlb d() {
        zlb zlbVar;
        ArrayList arrayList = b;
        synchronized (arrayList) {
            zlbVar = arrayList.isEmpty() ? new zlb() : (zlb) arrayList.remove(arrayList.size() - 1);
        }
        return zlbVar;
    }

    public final zlb a(int i) {
        zlb d = d();
        d.a = this.a.obtainMessage(i);
        return d;
    }

    public final zlb b(int i, int i2, int i3) {
        zlb d = d();
        d.a = this.a.obtainMessage(i, i2, i3);
        return d;
    }

    public final zlb c(int i, Object obj) {
        zlb d = d();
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
        y1f.f(i != 0);
        this.a.removeMessages(i);
    }

    public final void h(int i) {
        this.a.sendEmptyMessage(i);
    }
}
