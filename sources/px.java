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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class px implements Runnable {
    public static final /* synthetic */ px b = new px(14);
    public final /* synthetic */ byte a;

    public px(d79 d79Var, int i) {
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
                ArrayList arrayList = kv3.j;
                if (arrayList == null || arrayList.isEmpty()) {
                    kv3.j = null;
                    return;
                }
                ArrayList arrayList2 = kv3.j;
                kv3.j = null;
                if (kv3.k == null) {
                    int max = Math.max(1, Runtime.getRuntime().availableProcessors());
                    kv3 kv3Var = new kv3();
                    kv3Var.a = new ArrayList(10);
                    kv3Var.b = new SparseIntArray();
                    kv3Var.c = new ArrayList(10);
                    kv3Var.i = new o1(kv3Var, (byte) 26);
                    kv3Var.d = max;
                    kv3Var.f = Utilities.b.nextInt();
                    kv3.k = kv3Var;
                }
                Utilities.e.b(new ng(arrayList2, (byte) 4));
                return;
            case 7:
                try {
                    int i = b4e.a;
                    Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
                    if (e44.j != null) {
                        e44.a().c();
                    }
                    Trace.endSection();
                    return;
                } catch (Throwable th) {
                    int i2 = b4e.a;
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
                cd5[] cd5VarArr = epb.a;
                q28.f(aee.w0).k(2, 0);
                an.i3(epb.o, 1000L);
                LaunchActivity.R().getFragmentView();
                return;
            case 11:
                fqd.j = false;
                fqd.l(false);
                return;
            case 12:
                fqd.k = false;
                fqd.l(true);
                return;
            case 13:
                dqe dqeVar = dqe.X;
                if (dqeVar != null) {
                    cqe cqeVar = dqeVar.b;
                    int i3 = cqe.h;
                    an.r(cqeVar.f.R);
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

    public /* synthetic */ px(ha3 ha3Var, String str, Bundle bundle, byte b2) {
        this.a = b2;
    }

    public /* synthetic */ px(Binder binder, Object obj, byte b2) {
        this.a = b2;
    }

    public /* synthetic */ px(Object obj, byte b2) {
        this.a = b2;
    }

    public /* synthetic */ px(byte b2) {
        this.a = b2;
    }

    public px(ha3 ha3Var, int i, Bundle bundle) {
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
