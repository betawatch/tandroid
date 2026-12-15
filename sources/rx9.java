// default package

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class rx9 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ cy9 b;
    public final /* synthetic */ yx9 c;
    public final /* synthetic */ long d;
    public final /* synthetic */ File e;
    public final /* synthetic */ boolean f;

    public /* synthetic */ rx9(cy9 cy9Var, yx9 yx9Var, long j, File file, boolean z) {
        this.b = cy9Var;
        this.c = yx9Var;
        this.d = j;
        this.e = file;
        this.f = z;
    }

    private final void a() {
        cy9 cy9Var = this.b;
        yx9 yx9Var = this.c;
        File file = this.e;
        long j = this.d;
        boolean z = this.f;
        synchronized (cy9Var.g) {
            if (cy9Var.I || yx9Var.d || yx9Var.e) {
                return;
            }
            yx9Var.e = true;
            ((eub) cy9Var.e).b(yx9Var.a, file.length(), file);
            cy9Var.i.post(new rx9(cy9Var, yx9Var, j, file, z));
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        dub dubVar;
        dub dubVar2;
        switch (this.a) {
            case 0:
                a();
                return;
            default:
                cy9 cy9Var = this.b;
                yx9 yx9Var = this.c;
                long j = this.d;
                File file = this.e;
                boolean z = this.f;
                int i = cy9Var.b0;
                if (i == 10 || i == 9) {
                    return;
                }
                cy9Var.x(8);
                cy9Var.m.b("output completed: generation=" + yx9Var.a + ", durationMs=" + j + ", size=" + file.length() + ", hasAudio=" + z);
                cy9Var.m("completed");
                ul4 ul4Var = cy9Var.d;
                long j2 = yx9Var.a;
                r rVar = (r) ul4Var.b;
                dx5 dx5Var = rVar.W;
                if (dx5Var != null) {
                    rVar.W = null;
                    rVar.m0 = true;
                    eub eubVar = rVar.U;
                    if (eubVar == null) {
                        dubVar2 = null;
                    } else {
                        synchronized (eubVar) {
                            cub cubVar = (cub) eubVar.c.get(Long.valueOf(j2));
                            if (cubVar == null || cubVar.e) {
                                dubVar = new dub(file.length(), null, null, null, null);
                            } else {
                                dubVar = new dub(Math.max(cubVar.c, file.length()), cubVar.f, cubVar.g, cubVar.h, cubVar.i);
                            }
                        }
                        dubVar2 = dubVar;
                    }
                    qoc i2 = rVar.i(file, j, dubVar2);
                    i2.t = !z;
                    qu6 qu6Var = new qu6(0, file.getAbsolutePath(), 0, true, 0, 0);
                    qu6Var.x = dx5Var.c;
                    qu6Var.y = dx5Var.d;
                    rVar.f.I(qu6Var, i2, dx5Var.a, dx5Var.b, false, dx5Var.e);
                    eub eubVar2 = rVar.U;
                    if (eubVar2 != null) {
                        eubVar2.d(false);
                    }
                    rVar.U = null;
                    MediaController.y().W(false);
                    if (rVar.b0) {
                        rVar.b0 = false;
                        rVar.Q = null;
                    }
                }
                if (cy9Var.H) {
                    cy9Var.s();
                    return;
                }
                return;
        }
    }

    public /* synthetic */ rx9(cy9 cy9Var, yx9 yx9Var, File file, long j, boolean z) {
        this.b = cy9Var;
        this.c = yx9Var;
        this.e = file;
        this.d = j;
        this.f = z;
    }
}
