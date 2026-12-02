// default package

import android.os.Binder;
import android.os.Bundle;
import android.os.Trace;
import android.util.SparseIntArray;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class rv implements Runnable {
    public static final /* synthetic */ rv b = new rv(14);
    public final /* synthetic */ byte a;

    public rv(jc9 jc9Var, int i) {
        this.a = (byte) 1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                return;
            case 6:
                ArrayList arrayList = bq3.j;
                if (arrayList == null || arrayList.isEmpty()) {
                    bq3.j = null;
                    return;
                }
                ArrayList arrayList2 = bq3.j;
                bq3.j = null;
                if (bq3.k == null) {
                    int max = Math.max(1, Runtime.getRuntime().availableProcessors());
                    bq3 bq3Var = new bq3();
                    bq3Var.a = new ArrayList(10);
                    bq3Var.b = new SparseIntArray();
                    bq3Var.c = new ArrayList(10);
                    bq3Var.i = new p1(bq3Var, (byte) 26);
                    bq3Var.d = max;
                    bq3Var.f = Utilities.b.nextInt();
                    bq3.k = bq3Var;
                }
                Utilities.e.c(new re(arrayList2, (byte) 4));
                return;
            case 7:
                try {
                    int i = s6c.a;
                    Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
                    if (py3.j != null) {
                        py3.a().c();
                    }
                    Trace.endSection();
                    return;
                } catch (Throwable th) {
                    int i2 = s6c.a;
                    Trace.endSection();
                    throw th;
                }
            case 8:
                return;
            case 9:
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                return;
            case 10:
                Utilities.b.nextInt();
                d45[] d45VarArr = vbb.a;
                or7.f(dgc.t0).k(2, 0);
                gl.e3(vbb.o, 1000L);
                LaunchActivity.Q().getFragmentView();
                return;
            case 11:
                etb.j = false;
                etb.l(false);
                return;
            case 12:
                etb.k = false;
                etb.l(true);
                return;
            case 13:
                mqc mqcVar = mqc.U;
                if (mqcVar != null) {
                    lqc lqcVar = mqcVar.b;
                    int i3 = lqc.h;
                    gl.r(lqcVar.f.O);
                    return;
                }
                return;
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            default:
                return;
        }
    }

    public /* synthetic */ rv(v63 v63Var, String str, Bundle bundle, byte b2) {
        this.a = b2;
    }

    public /* synthetic */ rv(Binder binder, Object obj, byte b2) {
        this.a = b2;
    }

    public /* synthetic */ rv(Object obj, byte b2) {
        this.a = b2;
    }

    public /* synthetic */ rv(byte b2) {
        this.a = b2;
    }

    public rv(v63 v63Var, int i, Bundle bundle) {
        this.a = (byte) 2;
    }

    private final void a() {
    }

    private final void b() {
    }

    private final void c() {
    }

    private final void d() {
    }

    private final void e() {
    }

    private final void f() {
    }

    private final void g() {
    }

    private final /* synthetic */ void h() {
    }

    private final void i() {
    }

    private final void j() {
    }

    private final void k() {
    }

    private final void l() {
    }

    private final void m() {
    }

    private final void n() {
    }

    private final void o() {
    }

    private final void p() {
    }
}
