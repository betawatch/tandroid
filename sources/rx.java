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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class rx implements Runnable {
    public static final /* synthetic */ rx b = new rx(14);
    public final /* synthetic */ byte a;

    public rx(zp8 zp8Var, int i) {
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
                ArrayList arrayList = rv3.j;
                if (arrayList == null || arrayList.isEmpty()) {
                    rv3.j = null;
                    return;
                }
                ArrayList arrayList2 = rv3.j;
                rv3.j = null;
                if (rv3.k == null) {
                    int max = Math.max(1, Runtime.getRuntime().availableProcessors());
                    rv3 rv3Var = new rv3();
                    rv3Var.a = new ArrayList(10);
                    rv3Var.b = new SparseIntArray();
                    rv3Var.c = new ArrayList(10);
                    rv3Var.i = new o1(rv3Var, (byte) 26);
                    rv3Var.d = max;
                    rv3Var.f = Utilities.b.nextInt();
                    rv3.k = rv3Var;
                }
                Utilities.e.b(new og(arrayList2, (byte) 4));
                return;
            case 7:
                try {
                    int i = kmc.a;
                    Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
                    if (k44.j != null) {
                        k44.a().c();
                    }
                    Trace.endSection();
                    return;
                } catch (Throwable th) {
                    int i2 = kmc.a;
                    Trace.endSection();
                    throw th;
                }
            case 8:
                return;
            case 9:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                return;
            case 10:
                Utilities.b.nextInt();
                jd5[] jd5VarArr = kqb.a;
                j38.f(hwc.w0).k(2, 0);
                cn.h3(kqb.o, 1000L);
                LaunchActivity.R().getFragmentView();
                return;
            case 11:
                l8c.j = false;
                l8c.l(false);
                return;
            case 12:
                l8c.k = false;
                l8c.l(true);
                return;
            case 13:
                k8d k8dVar = k8d.X;
                if (k8dVar != null) {
                    j8d j8dVar = k8dVar.b;
                    int i3 = j8d.h;
                    cn.r(j8dVar.f.R);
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

    public /* synthetic */ rx(ra3 ra3Var, String str, Bundle bundle, byte b2) {
        this.a = b2;
    }

    public /* synthetic */ rx(Binder binder, Object obj, byte b2) {
        this.a = b2;
    }

    public /* synthetic */ rx(Object obj, byte b2) {
        this.a = b2;
    }

    public /* synthetic */ rx(byte b2) {
        this.a = b2;
    }

    public rx(ra3 ra3Var, int i, Bundle bundle) {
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
