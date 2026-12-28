// default package

import android.os.Handler;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class cpb {
    public static final ArrayList b = new ArrayList(50);
    public final Handler a;

    public cpb(Handler handler) {
        this.a = handler;
    }

    public static bpb e() {
        bpb bpbVar;
        ArrayList arrayList = b;
        synchronized (arrayList) {
            bpbVar = arrayList.isEmpty() ? new bpb() : (bpb) arrayList.remove(arrayList.size() - 1);
        }
        return bpbVar;
    }

    public final bpb a(int i) {
        bpb e = e();
        e.a = this.a.obtainMessage(i);
        return e;
    }

    public final bpb b(int i, int i2, int i3) {
        bpb e = e();
        e.a = this.a.obtainMessage(i, i2, i3);
        return e;
    }

    public final bpb c(int i, Object obj) {
        bpb e = e();
        e.a = this.a.obtainMessage(i, obj);
        return e;
    }

    public final bpb d(Object obj, int i, int i2, int i3) {
        bpb e = e();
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
        evh.f(i != 0);
        this.a.removeMessages(i);
    }

    public final void j(int i) {
        this.a.sendEmptyMessage(i);
    }

    public final void k(int i, int i2) {
        this.a.sendEmptyMessageDelayed(i, i2);
    }
}
