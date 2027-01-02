// default package

import android.os.Handler;
import android.os.HandlerThread;
import java.util.ArrayList;
import org.telegram.messenger.voip.NativeInstance;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class i11 implements o01 {
    public final HandlerThread a;
    public final Handler b;
    public final l11 c;
    public final z01 d;
    public final NativeInstance e;
    public final h11 f;
    public final Object g = new Object();
    public boolean h;
    public final g11 i;

    public i11(int i, j0c j0cVar, int i2, NativeInstance nativeInstance, h11 h11Var) {
        this.e = nativeInstance;
        this.f = h11Var;
        HandlerThread handlerThread = new HandlerThread("BroadcastListener");
        this.a = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.b = handler;
        this.c = new l11(i, j0cVar, i2, false, new e60(handler, (byte) 0), null);
        this.d = new z01(this, true);
        this.i = new g11(nativeInstance);
    }

    @Override // o01
    public final void b(v01 v01Var) {
        synchronized (this.g) {
            if (this.h) {
                return;
            }
            int i = v01Var.d;
            if (i > 0 && !this.e.deliverListenerAudio(v01Var.a, v01Var.c, i)) {
                d("segment " + v01Var.a + " was not queued");
            }
            ArrayList arrayList = v01Var.f;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                y01 y01Var = (y01) obj;
                if (!this.i.a(v01Var.a, y01Var)) {
                    this.e.deliverListenerVideo(v01Var.a, y01Var.d, y01Var.e);
                }
            }
        }
    }

    @Override // o01
    public final void d(String str) {
        if (i21.a) {
            xc4.b("[BroadcastListener] ".concat(str));
        }
    }

    @Override // o01
    public final void e(f01 f01Var) {
        this.c.b(f01Var);
    }

    @Override // o01
    public final void f() {
        boolean z;
        h11 h11Var = this.f;
        synchronized (this.g) {
            z = this.h;
        }
        if (z) {
            return;
        }
        h11Var.onRejoinRequested();
    }

    @Override // o01
    public final void g(long j, int i, long j2) {
        synchronized (this.g) {
            if (this.h) {
                return;
            }
            this.e.playListenerAudio(j, j2 * 1000, i);
            this.i.d(j, i, j2);
        }
    }

    @Override // o01
    public final long h() {
        return System.nanoTime() / 1000000;
    }

    @Override // o01
    public final ri i(s01 s01Var, r01 r01Var) {
        return this.c.a(s01Var, new n(s01Var, r01Var, (byte) 28));
    }

    @Override // o01
    public final n01 j(Runnable runnable, long j) {
        d20 d20Var = new d20(this, runnable, (byte) 29);
        this.b.postDelayed(d20Var, Math.max(0L, j));
        return new n(this, d20Var, (byte) 27);
    }

    public final void k() {
        synchronized (this.g) {
            this.h = true;
        }
        g11 g11Var = this.i;
        g11Var.f = true;
        ArrayList arrayList = new ArrayList(g11Var.b.keySet());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            g11Var.e((String) obj);
        }
        g11Var.e.clear();
        this.b.post(new zs0(this, (byte) 12));
    }

    @Override // o01
    public final void a(float f) {
    }

    @Override // o01
    public final void c(long j) {
    }
}
