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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class sv implements Runnable {
    public static final /* synthetic */ sv b = new sv(14);
    public final /* synthetic */ byte a;

    public sv(es8 es8Var, int i) {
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
                ArrayList arrayList = ip3.j;
                if (arrayList == null || arrayList.isEmpty()) {
                    ip3.j = null;
                    return;
                }
                ArrayList arrayList2 = ip3.j;
                ip3.j = null;
                if (ip3.k == null) {
                    int max = Math.max(1, Runtime.getRuntime().availableProcessors());
                    ip3 ip3Var = new ip3();
                    ip3Var.a = new ArrayList(10);
                    ip3Var.b = new SparseIntArray();
                    ip3Var.c = new ArrayList(10);
                    ip3Var.i = new p1(ip3Var, (byte) 24);
                    ip3Var.d = max;
                    ip3Var.f = Utilities.b.nextInt();
                    ip3.k = ip3Var;
                }
                Utilities.e.c(new se(arrayList2, (byte) 4));
                return;
            case 7:
                try {
                    int i = l5c.a;
                    Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
                    if (sx3.j != null) {
                        sx3.a().c();
                    }
                    Trace.endSection();
                    return;
                } catch (Throwable th) {
                    int i2 = l5c.a;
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
                g35[] g35VarArr = pab.a;
                lq7.f(wec.t0).k(2, 0);
                hl.e3(pab.o, 1000L);
                LaunchActivity.Q().getFragmentView();
                return;
            case 11:
                xrb.j = false;
                xrb.l(false);
                return;
            case 12:
                xrb.k = false;
                xrb.l(true);
                return;
            case 13:
                fpc fpcVar = fpc.U;
                if (fpcVar != null) {
                    epc epcVar = fpcVar.b;
                    int i3 = epc.h;
                    hl.r(epcVar.f.O);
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

    public /* synthetic */ sv(a63 a63Var, String str, Bundle bundle, byte b2) {
        this.a = b2;
    }

    public /* synthetic */ sv(Binder binder, Object obj, byte b2) {
        this.a = b2;
    }

    public /* synthetic */ sv(Object obj, byte b2) {
        this.a = b2;
    }

    public /* synthetic */ sv(byte b2) {
        this.a = b2;
    }

    public sv(a63 a63Var, int i, Bundle bundle) {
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
