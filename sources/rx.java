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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class rx implements Runnable {
    public static final /* synthetic */ rx b = new rx(14);
    public final /* synthetic */ byte a;

    public rx(ap8 ap8Var, int i) {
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
                ArrayList arrayList = pv3.j;
                if (arrayList == null || arrayList.isEmpty()) {
                    pv3.j = null;
                    return;
                }
                ArrayList arrayList2 = pv3.j;
                pv3.j = null;
                if (pv3.k == null) {
                    int max = Math.max(1, Runtime.getRuntime().availableProcessors());
                    pv3 pv3Var = new pv3();
                    pv3Var.a = new ArrayList(10);
                    pv3Var.b = new SparseIntArray();
                    pv3Var.c = new ArrayList(10);
                    pv3Var.i = new o1(pv3Var, (byte) 26);
                    pv3Var.d = max;
                    pv3Var.f = Utilities.b.nextInt();
                    pv3.k = pv3Var;
                }
                Utilities.e.b(new og(arrayList2, (byte) 4));
                return;
            case 7:
                try {
                    int i = alc.a;
                    Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
                    if (i44.j != null) {
                        i44.a().c();
                    }
                    Trace.endSection();
                    return;
                } catch (Throwable th) {
                    int i2 = alc.a;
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
                gd5[] gd5VarArr = lpb.a;
                v28.f(yuc.w0).k(2, 0);
                cn.h3(lpb.o, 1000L);
                LaunchActivity.R().getFragmentView();
                return;
            case 11:
                d7c.j = false;
                d7c.l(false);
                return;
            case 12:
                d7c.k = false;
                d7c.l(true);
                return;
            case 13:
                z6d z6dVar = z6d.X;
                if (z6dVar != null) {
                    y6d y6dVar = z6dVar.b;
                    int i3 = y6d.h;
                    cn.r(y6dVar.f.R);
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

    public /* synthetic */ rx(pa3 pa3Var, String str, Bundle bundle, byte b2) {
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

    public rx(pa3 pa3Var, int i, Bundle bundle) {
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
