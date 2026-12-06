// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class qe implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ mkc e;
    public final /* synthetic */ long f;

    public /* synthetic */ qe(int i, long j, long j2, mkc mkcVar, long j3, byte b) {
        this.a = b;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.e = mkcVar;
        this.f = j3;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0070  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        nvb b83Var;
        switch (this.a) {
            case 0:
                int i = this.b;
                long j = x4b.v(i, false).m().amount;
                long j2 = this.c;
                mkc mkcVar = this.e;
                long j3 = this.f;
                if (j >= j2) {
                    mkcVar.a(Long.valueOf(j3));
                    break;
                } else {
                    Activity v0 = ul.v0();
                    e S = LaunchActivity.S();
                    if (!PhotoViewer.r0().V0()) {
                        if (S == null) {
                            b83Var = null;
                        } else if (!S.hasShownSheet()) {
                            b83Var = S.getResourceProvider();
                        }
                        nvb nvbVar = b83Var;
                        if (v0 == null) {
                            long j4 = this.d;
                            new q6b(v0, nvbVar, j2, 13, ai3.r(i, j4), new kf(mkcVar, j3, (byte) 0), j4).show();
                            break;
                        }
                    }
                    b83Var = new b83();
                    nvb nvbVar2 = b83Var;
                    if (v0 == null) {
                    }
                }
                break;
            default:
                int i2 = this.b;
                qe qeVar = new qe(i2, this.c, this.d, this.e, this.f, (byte) 0);
                if (!x4b.v(i2, false).e) {
                    x4b v = x4b.v(i2, false);
                    v.e = false;
                    v.n(qeVar, false, true);
                    v.e = true;
                    break;
                } else {
                    qeVar.run();
                    break;
                }
        }
    }
}
