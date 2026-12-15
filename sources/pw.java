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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class pw implements Runnable {
    public static final /* synthetic */ pw b = new pw(14);
    public final /* synthetic */ byte a;

    public pw(c09 c09Var, int i) {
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
                ArrayList arrayList = vr3.j;
                if (arrayList == null || arrayList.isEmpty()) {
                    vr3.j = null;
                    return;
                }
                ArrayList arrayList2 = vr3.j;
                vr3.j = null;
                if (vr3.k == null) {
                    int max = Math.max(1, Runtime.getRuntime().availableProcessors());
                    vr3 vr3Var = new vr3();
                    vr3Var.a = new ArrayList(10);
                    vr3Var.b = new SparseIntArray();
                    vr3Var.c = new ArrayList(10);
                    vr3Var.i = new p1(vr3Var, (byte) 26);
                    vr3Var.d = max;
                    vr3Var.f = Utilities.b.nextInt();
                    vr3.k = vr3Var;
                }
                Utilities.e.b(new nf(arrayList2, (byte) 4));
                return;
            case 7:
                try {
                    int i = xbc.a;
                    Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
                    if (i04.j != null) {
                        i04.a().c();
                    }
                    Trace.endSection();
                    return;
                } catch (Throwable th) {
                    int i2 = xbc.a;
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
                m75[] m75VarArr = ugb.a;
                uv7.f(ilc.t0).k(2, 0);
                bm.g3(ugb.o, 1000L);
                LaunchActivity.Q().getFragmentView();
                return;
            case 11:
                gyb.j = false;
                gyb.l(false);
                return;
            case 12:
                gyb.k = false;
                gyb.l(true);
                return;
            case 13:
                rvc rvcVar = rvc.U;
                if (rvcVar != null) {
                    qvc qvcVar = rvcVar.b;
                    int i3 = qvc.h;
                    bm.r(qvcVar.f.O);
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
