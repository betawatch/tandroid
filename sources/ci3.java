// default package

import android.graphics.Point;
import android.graphics.RectF;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ci3 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ fq7 e;
    public final /* synthetic */ TLObject f;
    public final /* synthetic */ TLObject h;

    public /* synthetic */ ci3(dk3 dk3Var, jlb jlbVar, long j, boolean z, w8d w8dVar, boolean z2) {
        this.e = dk3Var;
        this.f = jlbVar;
        this.c = j;
        this.b = z;
        this.h = w8dVar;
        this.d = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.h;
        TLObject tLObject2 = this.f;
        fq7 fq7Var = this.e;
        switch (b) {
            case 0:
                dk3 dk3Var = (dk3) fq7Var;
                jlb jlbVar = (jlb) tLObject2;
                w8d w8dVar = (w8d) tLObject;
                long j = this.c;
                boolean z = this.b;
                if (jlbVar == null) {
                    dk3Var.getMessagesController().V(0, j, z);
                    if (w8dVar != null && w8dVar.bot && this.d) {
                        dk3Var.getMessagesController().u(w8dVar.id);
                    }
                } else if (lc2.r0(jlbVar)) {
                    dk3Var.getMessagesController().V(0, j, z);
                } else {
                    dk3Var.getMessagesController().f0(-j, dk3Var.getMessagesController().b2(Long.valueOf(dk3Var.getUserConfig().e())), null, z, z);
                }
                dk3Var.getMessagesController().H(dk3Var.b3);
                break;
            default:
                e9b e9bVar = (e9b) fq7Var;
                i0d i0dVar = (i0d) tLObject2;
                j0c j0cVar = (j0c) tLObject;
                boolean z2 = this.b;
                long j2 = this.c;
                if (!z2) {
                    gb6.Q = gb6.g(e9bVar.b, e9bVar.c, i0dVar, j2, i0dVar.id, z2, j0cVar, true, this.d);
                }
                a9b a9bVar = e9bVar.J;
                if (a9bVar != null) {
                    a9bVar.f(false);
                }
                e9bVar.J = null;
                e9bVar.N = false;
                RectF rectF = e9bVar.L;
                Point point = pm.q;
                rectF.set(0.0f, 0.0f, point.x, point.y);
                e9bVar.K = pm.M(8.0f);
                e9bVar.p(true);
                e T = LaunchActivity.T();
                i0dVar.dialogId = j2;
                i0dVar.justUploaded = true;
                T.getOrCreateStoryViewer().J(e9bVar.b, i0dVar, null);
                jq7.f(e9bVar.c).k(jq7.H2, Long.valueOf(j0cVar.id));
                break;
        }
    }

    public /* synthetic */ ci3(e9b e9bVar, boolean z, i0d i0dVar, long j, j0c j0cVar, boolean z2) {
        this.e = e9bVar;
        this.b = z;
        this.f = i0dVar;
        this.c = j;
        this.h = j0cVar;
        this.d = z2;
    }
}
