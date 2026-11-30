// default package

import android.os.Handler;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ukb {
    public static final ArrayList b = new ArrayList(50);
    public final Handler a;

    public ukb(Handler handler) {
        this.a = handler;
    }

    public static tkb d() {
        tkb tkbVar;
        ArrayList arrayList = b;
        synchronized (arrayList) {
            tkbVar = arrayList.isEmpty() ? new tkb() : (tkb) arrayList.remove(arrayList.size() - 1);
        }
        return tkbVar;
    }

    public final tkb a(int i) {
        tkb d = d();
        d.a = this.a.obtainMessage(i);
        return d;
    }

    public final tkb b(int i, int i2, int i3) {
        tkb d = d();
        d.a = this.a.obtainMessage(i, i2, i3);
        return d;
    }

    public final tkb c(int i, Object obj) {
        tkb d = d();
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
        u0f.f(i != 0);
        this.a.removeMessages(i);
    }

    public final void h(int i) {
        this.a.sendEmptyMessage(i);
    }
}
