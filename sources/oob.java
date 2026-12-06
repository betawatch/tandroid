// default package

import android.os.Handler;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class oob {
    public static final ArrayList b = new ArrayList(50);
    public final Handler a;

    public oob(Handler handler) {
        this.a = handler;
    }

    public static nob d() {
        nob nobVar;
        ArrayList arrayList = b;
        synchronized (arrayList) {
            nobVar = arrayList.isEmpty() ? new nob() : (nob) arrayList.remove(arrayList.size() - 1);
        }
        return nobVar;
    }

    public final nob a(int i) {
        nob d = d();
        d.a = this.a.obtainMessage(i);
        return d;
    }

    public final nob b(int i, int i2, int i3) {
        nob d = d();
        d.a = this.a.obtainMessage(i, i2, i3);
        return d;
    }

    public final nob c(int i, Object obj) {
        nob d = d();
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
        u4f.f(i != 0);
        this.a.removeMessages(i);
    }

    public final void h(int i) {
        this.a.sendEmptyMessage(i);
    }
}
