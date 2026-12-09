// default package

import android.os.Handler;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class kpb {
    public static final ArrayList b = new ArrayList(50);
    public final Handler a;

    public kpb(Handler handler) {
        this.a = handler;
    }

    public static jpb d() {
        jpb jpbVar;
        ArrayList arrayList = b;
        synchronized (arrayList) {
            jpbVar = arrayList.isEmpty() ? new jpb() : (jpb) arrayList.remove(arrayList.size() - 1);
        }
        return jpbVar;
    }

    public final jpb a(int i) {
        jpb d = d();
        d.a = this.a.obtainMessage(i);
        return d;
    }

    public final jpb b(int i, int i2, int i3) {
        jpb d = d();
        d.a = this.a.obtainMessage(i, i2, i3);
        return d;
    }

    public final jpb c(int i, Object obj) {
        jpb d = d();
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
        p5f.f(i != 0);
        this.a.removeMessages(i);
    }

    public final void h(int i) {
        this.a.sendEmptyMessage(i);
    }
}
