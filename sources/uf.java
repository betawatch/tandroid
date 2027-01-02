// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class uf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ xjf e;
    public final /* synthetic */ long f;

    public /* synthetic */ uf(int i, long j, long j2, xjf xjfVar, long j3, byte b) {
        this.a = b;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.e = xjfVar;
        this.f = j3;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0070  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        ave e53Var;
        switch (this.a) {
            case 0:
                int i = this.b;
                long j = nva.v(i, false).m().amount;
                long j2 = this.c;
                xjf xjfVar = this.e;
                long j3 = this.f;
                if (j >= j2) {
                    xjfVar.a(Long.valueOf(j3));
                    break;
                } else {
                    Activity v0 = pm.v0();
                    e T = LaunchActivity.T();
                    if (!PhotoViewer.s0().W0()) {
                        if (T == null) {
                            e53Var = null;
                        } else if (!T.hasShownSheet()) {
                            e53Var = T.getResourceProvider();
                        }
                        ave aveVar = e53Var;
                        if (v0 == null) {
                            long j4 = this.d;
                            new dxa(v0, aveVar, j2, 13, pth.r(i, j4), new pg(xjfVar, j3, (byte) 0), j4).show();
                            break;
                        }
                    }
                    e53Var = new e53();
                    ave aveVar2 = e53Var;
                    if (v0 == null) {
                    }
                }
                break;
            default:
                int i2 = this.b;
                uf ufVar = new uf(i2, this.c, this.d, this.e, this.f, (byte) 0);
                if (!nva.v(i2, false).e) {
                    nva v = nva.v(i2, false);
                    v.e = false;
                    v.n(ufVar, false, true);
                    v.e = true;
                    break;
                } else {
                    ufVar.run();
                    break;
                }
        }
    }
}
