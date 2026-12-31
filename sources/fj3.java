// default package

import android.graphics.Point;
import android.graphics.RectF;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class fj3 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ ss7 e;
    public final /* synthetic */ TLObject f;
    public final /* synthetic */ TLObject h;

    public /* synthetic */ fj3(jl3 jl3Var, iqb iqbVar, long j, boolean z, s8d s8dVar, boolean z2) {
        this.e = jl3Var;
        this.f = iqbVar;
        this.c = j;
        this.b = z;
        this.h = s8dVar;
        this.d = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.h;
        TLObject tLObject2 = this.f;
        ss7 ss7Var = this.e;
        switch (b) {
            case 0:
                jl3 jl3Var = (jl3) ss7Var;
                iqb iqbVar = (iqb) tLObject2;
                s8d s8dVar = (s8d) tLObject;
                long j = this.c;
                boolean z = this.b;
                if (iqbVar == null) {
                    jl3Var.getMessagesController().V(0, j, z);
                    if (s8dVar != null && s8dVar.bot && this.d) {
                        jl3Var.getMessagesController().u(s8dVar.id);
                    }
                } else if (gd2.r0(iqbVar)) {
                    jl3Var.getMessagesController().V(0, j, z);
                } else {
                    jl3Var.getMessagesController().f0(-j, jl3Var.getMessagesController().b2(Long.valueOf(jl3Var.getUserConfig().e())), null, z, z);
                }
                jl3Var.getMessagesController().H(jl3Var.b3);
                break;
            default:
                neb nebVar = (neb) ss7Var;
                e0d e0dVar = (e0d) tLObject2;
                c2c c2cVar = (c2c) tLObject;
                boolean z2 = this.b;
                long j2 = this.c;
                if (!z2) {
                    id6.Q = id6.g(nebVar.b, nebVar.c, e0dVar, j2, e0dVar.id, z2, c2cVar, true, this.d);
                }
                jeb jebVar = nebVar.J;
                if (jebVar != null) {
                    jebVar.f(false);
                }
                nebVar.J = null;
                nebVar.N = false;
                RectF rectF = nebVar.L;
                Point point = pm.q;
                rectF.set(0.0f, 0.0f, point.x, point.y);
                nebVar.K = pm.M(8.0f);
                nebVar.p(true);
                e T = LaunchActivity.T();
                e0dVar.dialogId = j2;
                e0dVar.justUploaded = true;
                T.getOrCreateStoryViewer().J(nebVar.b, e0dVar, null);
                ws7.f(nebVar.c).k(ws7.H2, Long.valueOf(c2cVar.id));
                break;
        }
    }

    public /* synthetic */ fj3(neb nebVar, boolean z, e0d e0dVar, long j, c2c c2cVar, boolean z2) {
        this.e = nebVar;
        this.b = z;
        this.f = e0dVar;
        this.c = j;
        this.h = c2cVar;
        this.d = z2;
    }
}
