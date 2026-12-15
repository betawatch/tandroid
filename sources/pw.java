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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class pw implements Runnable {
    public static final /* synthetic */ pw b = new pw(14);
    public final /* synthetic */ byte a;

    public pw(zz8 zz8Var, int i) {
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
                ArrayList arrayList = ur3.j;
                if (arrayList == null || arrayList.isEmpty()) {
                    ur3.j = null;
                    return;
                }
                ArrayList arrayList2 = ur3.j;
                ur3.j = null;
                if (ur3.k == null) {
                    int max = Math.max(1, Runtime.getRuntime().availableProcessors());
                    ur3 ur3Var = new ur3();
                    ur3Var.a = new ArrayList(10);
                    ur3Var.b = new SparseIntArray();
                    ur3Var.c = new ArrayList(10);
                    ur3Var.i = new p1(ur3Var, (byte) 26);
                    ur3Var.d = max;
                    ur3Var.f = Utilities.b.nextInt();
                    ur3.k = ur3Var;
                }
                Utilities.e.b(new nf(arrayList2, (byte) 4));
                return;
            case 7:
                try {
                    int i = tbc.a;
                    Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
                    if (h04.j != null) {
                        h04.a().c();
                    }
                    Trace.endSection();
                    return;
                } catch (Throwable th) {
                    int i2 = tbc.a;
                    Trace.endSection();
                    throw th;
                }
            case 8:
                return;
            case 9:
                ConcurrentHashMap concurrentHashMap = MediaController.K1;
                return;
            case 10:
                Utilities.b.nextInt();
                j75[] j75VarArr = rgb.a;
                rv7.f(dlc.t0).k(2, 0);
                bm.g3(rgb.o, 1000L);
                LaunchActivity.Q().getFragmentView();
                return;
            case 11:
                cyb.j = false;
                cyb.l(false);
                return;
            case 12:
                cyb.k = false;
                cyb.l(true);
                return;
            case 13:
                nvc nvcVar = nvc.U;
                if (nvcVar != null) {
                    mvc mvcVar = nvcVar.b;
                    int i3 = mvc.h;
                    bm.r(mvcVar.f.O);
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
