// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class je implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ qic e;
    public final /* synthetic */ long f;

    public /* synthetic */ je(int i, long j, long j2, qic qicVar, long j3, byte b) {
        this.a = b;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.e = qicVar;
        this.f = j3;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0070  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        stb w73Var;
        switch (this.a) {
            case 0:
                int i = this.b;
                long j = c3b.v(i, false).m().amount;
                long j2 = this.c;
                qic qicVar = this.e;
                long j3 = this.f;
                if (j >= j2) {
                    qicVar.a(Long.valueOf(j3));
                    break;
                } else {
                    Activity v0 = ol.v0();
                    e S = LaunchActivity.S();
                    if (!PhotoViewer.r0().V0()) {
                        if (S == null) {
                            w73Var = null;
                        } else if (!S.hasShownSheet()) {
                            w73Var = S.getResourceProvider();
                        }
                        stb stbVar = w73Var;
                        if (v0 == null) {
                            long j4 = this.d;
                            new v4b(v0, stbVar, j2, 13, uh3.r(i, j4), new cf(qicVar, j3, (byte) 0), j4).show();
                            break;
                        }
                    }
                    w73Var = new w73();
                    stb stbVar2 = w73Var;
                    if (v0 == null) {
                    }
                }
                break;
            default:
                int i2 = this.b;
                je jeVar = new je(i2, this.c, this.d, this.e, this.f, (byte) 0);
                if (!c3b.v(i2, false).e) {
                    c3b v = c3b.v(i2, false);
                    v.e = false;
                    v.n(jeVar, false, true);
                    v.e = true;
                    break;
                } else {
                    jeVar.run();
                    break;
                }
        }
    }
}
