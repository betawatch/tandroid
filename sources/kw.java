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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class kw implements Runnable {
    public static final /* synthetic */ kw b = new kw(14);
    public final /* synthetic */ byte a;

    public kw(cp8 cp8Var, int i) {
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
                ArrayList arrayList = cr3.j;
                if (arrayList == null || arrayList.isEmpty()) {
                    cr3.j = null;
                    return;
                }
                ArrayList arrayList2 = cr3.j;
                cr3.j = null;
                if (cr3.k == null) {
                    int max = Math.max(1, Runtime.getRuntime().availableProcessors());
                    cr3 cr3Var = new cr3();
                    cr3Var.a = new ArrayList(10);
                    cr3Var.b = new SparseIntArray();
                    cr3Var.c = new ArrayList(10);
                    cr3Var.i = new p1(cr3Var, (byte) 26);
                    cr3Var.d = max;
                    cr3Var.f = Utilities.b.nextInt();
                    cr3.k = cr3Var;
                }
                Utilities.e.b(new gf(arrayList2, (byte) 4));
                return;
            case 7:
                try {
                    int i = f9c.a;
                    Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
                    if (pz3.j != null) {
                        pz3.a().c();
                    }
                    Trace.endSection();
                    return;
                } catch (Throwable th) {
                    int i2 = f9c.a;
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
                n55[] n55VarArr = meb.a;
                yt7.f(uic.t0).k(2, 0);
                ul.f3(meb.o, 1000L);
                LaunchActivity.Q().getFragmentView();
                return;
            case 11:
                svb.j = false;
                svb.l(false);
                return;
            case 12:
                svb.k = false;
                svb.l(true);
                return;
            case 13:
                dtc dtcVar = dtc.U;
                if (dtcVar != null) {
                    ctc ctcVar = dtcVar.b;
                    int i3 = ctc.h;
                    ul.r(ctcVar.f.O);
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

    public /* synthetic */ kw(s73 s73Var, String str, Bundle bundle, byte b2) {
        this.a = b2;
    }

    public /* synthetic */ kw(Binder binder, Object obj, byte b2) {
        this.a = b2;
    }

    public /* synthetic */ kw(Object obj, byte b2) {
        this.a = b2;
    }

    public /* synthetic */ kw(byte b2) {
        this.a = b2;
    }

    public kw(s73 s73Var, int i, Bundle bundle) {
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
