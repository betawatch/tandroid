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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class pw implements Runnable {
    public static final /* synthetic */ pw b = new pw(14);
    public final /* synthetic */ byte a;

    public pw(sm9 sm9Var, int i) {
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
                ArrayList arrayList = fr3.j;
                if (arrayList == null || arrayList.isEmpty()) {
                    fr3.j = null;
                    return;
                }
                ArrayList arrayList2 = fr3.j;
                fr3.j = null;
                if (fr3.k == null) {
                    int max = Math.max(1, Runtime.getRuntime().availableProcessors());
                    fr3 fr3Var = new fr3();
                    fr3Var.a = new ArrayList(10);
                    fr3Var.b = new SparseIntArray();
                    fr3Var.c = new ArrayList(10);
                    fr3Var.i = new p1(fr3Var, (byte) 26);
                    fr3Var.d = max;
                    fr3Var.f = Utilities.b.nextInt();
                    fr3.k = fr3Var;
                }
                Utilities.e.b(new nf(arrayList2, (byte) 4));
                return;
            case 7:
                try {
                    int i = z9c.a;
                    Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
                    if (tz3.j != null) {
                        tz3.a().c();
                    }
                    Trace.endSection();
                    return;
                } catch (Throwable th) {
                    int i2 = z9c.a;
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
                r65[] r65VarArr = hfb.a;
                dv7.f(njc.t0).k(2, 0);
                bm.g3(hfb.o, 1000L);
                LaunchActivity.Q().getFragmentView();
                return;
            case 11:
                nwb.j = false;
                nwb.l(false);
                return;
            case 12:
                nwb.k = false;
                nwb.l(true);
                return;
            case 13:
                vtc vtcVar = vtc.U;
                if (vtcVar != null) {
                    utc utcVar = vtcVar.b;
                    int i3 = utc.h;
                    bm.r(utcVar.f.O);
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

    public /* synthetic */ pw(y73 y73Var, String str, Bundle bundle, byte b2) {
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

    public pw(y73 y73Var, int i, Bundle bundle) {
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
