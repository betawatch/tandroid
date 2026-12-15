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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class pw implements Runnable {
    public static final /* synthetic */ pw b = new pw(14);
    public final /* synthetic */ byte a;

    public pw(uz8 uz8Var, int i) {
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
                ArrayList arrayList = sr3.j;
                if (arrayList == null || arrayList.isEmpty()) {
                    sr3.j = null;
                    return;
                }
                ArrayList arrayList2 = sr3.j;
                sr3.j = null;
                if (sr3.k == null) {
                    int max = Math.max(1, Runtime.getRuntime().availableProcessors());
                    sr3 sr3Var = new sr3();
                    sr3Var.a = new ArrayList(10);
                    sr3Var.b = new SparseIntArray();
                    sr3Var.c = new ArrayList(10);
                    sr3Var.i = new p1(sr3Var, (byte) 26);
                    sr3Var.d = max;
                    sr3Var.f = Utilities.b.nextInt();
                    sr3.k = sr3Var;
                }
                Utilities.e.b(new nf(arrayList2, (byte) 4));
                return;
            case 7:
                try {
                    int i = mbc.a;
                    Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
                    if (f04.j != null) {
                        f04.a().c();
                    }
                    Trace.endSection();
                    return;
                } catch (Throwable th) {
                    int i2 = mbc.a;
                    Trace.endSection();
                    throw th;
                }
            case 8:
                return;
            case 9:
                ConcurrentHashMap concurrentHashMap = MediaController.J1;
                return;
            case 10:
                Utilities.b.nextInt();
                h75[] h75VarArr = ogb.a;
                ov7.f(wkc.t0).k(2, 0);
                bm.g3(ogb.o, 1000L);
                LaunchActivity.Q().getFragmentView();
                return;
            case 11:
                vxb.j = false;
                vxb.l(false);
                return;
            case 12:
                vxb.k = false;
                vxb.l(true);
                return;
            case 13:
                fvc fvcVar = fvc.U;
                if (fvcVar != null) {
                    evc evcVar = fvcVar.b;
                    int i3 = evc.h;
                    bm.r(evcVar.f.O);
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

    public /* synthetic */ pw(k83 k83Var, String str, Bundle bundle, byte b2) {
        this.a = b2;
    }

    public /* synthetic */ pw(Binder binder, Object obj, byte b2) {
        this.a = b2;
    }

    public /* synthetic */ pw(Object obj, byte b2) {
        this.a = b2;
    }

    public /* synthetic */ pw(byte b2) {
        this.a = b2;
    }

    public pw(k83 k83Var, int i, Bundle bundle) {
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
