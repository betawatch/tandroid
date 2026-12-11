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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ow implements Runnable {
    public static final /* synthetic */ ow b = new ow(14);
    public final /* synthetic */ byte a;

    public ow(q79 q79Var, int i) {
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
                ArrayList arrayList = er3.j;
                if (arrayList == null || arrayList.isEmpty()) {
                    er3.j = null;
                    return;
                }
                ArrayList arrayList2 = er3.j;
                er3.j = null;
                if (er3.k == null) {
                    int max = Math.max(1, Runtime.getRuntime().availableProcessors());
                    er3 er3Var = new er3();
                    er3Var.a = new ArrayList(10);
                    er3Var.b = new SparseIntArray();
                    er3Var.c = new ArrayList(10);
                    er3Var.i = new p1(er3Var, (byte) 26);
                    er3Var.d = max;
                    er3Var.f = Utilities.b.nextInt();
                    er3.k = er3Var;
                }
                Utilities.e.b(new mf(arrayList2, (byte) 4));
                return;
            case 7:
                try {
                    int i = t9c.a;
                    Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
                    if (rz3.j != null) {
                        rz3.a().c();
                    }
                    Trace.endSection();
                    return;
                } catch (Throwable th) {
                    int i2 = t9c.a;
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
                r65[] r65VarArr = cfb.a;
                ru7.f(djc.t0).k(2, 0);
                am.g3(cfb.o, 1000L);
                LaunchActivity.Q().getFragmentView();
                return;
            case 11:
                jwb.j = false;
                jwb.l(false);
                return;
            case 12:
                jwb.k = false;
                jwb.l(true);
                return;
            case 13:
                mtc mtcVar = mtc.U;
                if (mtcVar != null) {
                    ltc ltcVar = mtcVar.b;
                    int i3 = ltc.h;
                    am.r(ltcVar.f.O);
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

    public /* synthetic */ ow(w73 w73Var, String str, Bundle bundle, byte b2) {
        this.a = b2;
    }

    public /* synthetic */ ow(Binder binder, Object obj, byte b2) {
        this.a = b2;
    }

    public /* synthetic */ ow(Object obj, byte b2) {
        this.a = b2;
    }

    public /* synthetic */ ow(byte b2) {
        this.a = b2;
    }

    public ow(w73 w73Var, int i, Bundle bundle) {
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
