// default package

import android.os.Handler;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class crb {
    public static final ArrayList b = new ArrayList(50);
    public final Handler a;

    public crb(Handler handler) {
        this.a = handler;
    }

    public static brb d() {
        brb brbVar;
        ArrayList arrayList = b;
        synchronized (arrayList) {
            brbVar = arrayList.isEmpty() ? new brb() : (brb) arrayList.remove(arrayList.size() - 1);
        }
        return brbVar;
    }

    public final brb a(int i) {
        brb d = d();
        d.a = this.a.obtainMessage(i);
        return d;
    }

    public final brb b(int i, int i2, int i3) {
        brb d = d();
        d.a = this.a.obtainMessage(i, i2, i3);
        return d;
    }

    public final brb c(int i, Object obj) {
        brb d = d();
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
        m7f.f(i != 0);
        this.a.removeMessages(i);
    }

    public final void h(int i) {
        this.a.sendEmptyMessage(i);
    }
}
