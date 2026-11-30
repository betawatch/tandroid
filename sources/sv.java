// default package

import android.os.Binder;
import android.os.Bundle;
import android.os.Trace;
import android.util.SparseIntArray;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class sv implements Runnable {
    public static final /* synthetic */ sv b = new sv(14);
    public final /* synthetic */ byte a;

    public sv(gh9 gh9Var, int i) {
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
                ArrayList arrayList = fp3.j;
                if (arrayList == null || arrayList.isEmpty()) {
                    fp3.j = null;
                    return;
                }
                ArrayList arrayList2 = fp3.j;
                fp3.j = null;
                if (fp3.k == null) {
                    int max = Math.max(1, Runtime.getRuntime().availableProcessors());
                    fp3 fp3Var = new fp3();
                    fp3Var.a = new ArrayList(10);
                    fp3Var.b = new SparseIntArray();
                    fp3Var.c = new ArrayList(10);
                    fp3Var.i = new p1(fp3Var, (byte) 24);
                    fp3Var.d = max;
                    fp3Var.f = Utilities.b.nextInt();
                    fp3.k = fp3Var;
                }
                Utilities.e.c(new re(arrayList2, (byte) 4));
                return;
            case 7:
                try {
                    int i = e4c.a;
                    Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
                    if (px3.j != null) {
                        px3.a().c();
                    }
                    Trace.endSection();
                    return;
                } catch (Throwable th) {
                    int i2 = e4c.a;
                    Trace.endSection();
                    throw th;
                }
            case 8:
                return;
            case 9:
                String[] strArr = MediaController.W1;
                return;
            case 10:
                Utilities.b.nextInt();
                l25[] l25VarArr = i9b.a;
                ep7.f(pdc.t0).k(2, 0);
                gl.e3(i9b.o, 1000L);
                LaunchActivity.Q().getFragmentView();
                return;
            case 11:
                pqb.j = false;
                pqb.l(false);
                return;
            case 12:
                pqb.k = false;
                pqb.l(true);
                return;
            case 13:
                wnc wncVar = wnc.U;
                if (wncVar != null) {
                    vnc vncVar = wncVar.b;
                    int i3 = vnc.h;
                    gl.r(vncVar.f.O);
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

    public /* synthetic */ sv(y53 y53Var, String str, Bundle bundle, byte b2) {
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

    public sv(y53 y53Var, int i, Bundle bundle) {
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
