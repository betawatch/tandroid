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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class ew implements Runnable {
    public static final /* synthetic */ ew b = new ew(14);
    public final /* synthetic */ byte a;

    public ew(yt8 yt8Var, int i) {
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
                ArrayList arrayList = wq3.j;
                if (arrayList == null || arrayList.isEmpty()) {
                    wq3.j = null;
                    return;
                }
                ArrayList arrayList2 = wq3.j;
                wq3.j = null;
                if (wq3.k == null) {
                    int max = Math.max(1, Runtime.getRuntime().availableProcessors());
                    wq3 wq3Var = new wq3();
                    wq3Var.a = new ArrayList(10);
                    wq3Var.b = new SparseIntArray();
                    wq3Var.c = new ArrayList(10);
                    wq3Var.i = new p1(wq3Var, (byte) 26);
                    wq3Var.d = max;
                    wq3Var.f = Utilities.b.nextInt();
                    wq3.k = wq3Var;
                }
                Utilities.e.c(new ze(arrayList2, (byte) 4));
                return;
            case 7:
                try {
                    int i = l7c.a;
                    Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
                    if (jz3.j != null) {
                        jz3.a().c();
                    }
                    Trace.endSection();
                    return;
                } catch (Throwable th) {
                    int i2 = l7c.a;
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
                y45[] y45VarArr = ncb.a;
                es7.f(ygc.t0).k(2, 0);
                ol.e3(ncb.o, 1000L);
                LaunchActivity.Q().getFragmentView();
                return;
            case 11:
                xtb.j = false;
                xtb.l(false);
                return;
            case 12:
                xtb.k = false;
                xtb.l(true);
                return;
            case 13:
                hrc hrcVar = hrc.U;
                if (hrcVar != null) {
                    grc grcVar = hrcVar.b;
                    int i3 = grc.h;
                    ol.r(grcVar.f.O);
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

    public /* synthetic */ ew(o73 o73Var, String str, Bundle bundle, byte b2) {
        this.a = b2;
    }

    public /* synthetic */ ew(Binder binder, Object obj, byte b2) {
        this.a = b2;
    }

    public /* synthetic */ ew(Object obj, byte b2) {
        this.a = b2;
    }

    public /* synthetic */ ew(byte b2) {
        this.a = b2;
    }

    public ew(o73 o73Var, int i, Bundle bundle) {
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
