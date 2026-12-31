// default package

import android.app.Activity;
import android.graphics.Typeface;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class l31 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ l31(int i, int i2, hp2 hp2Var, String str, boolean z) {
        this.e = str;
        this.b = i;
        this.d = z;
        this.c = i2;
        this.f = hp2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.Document e;
        byte b = this.a;
        boolean z = this.d;
        int i = this.c;
        int i2 = this.b;
        Object obj = this.f;
        Object obj2 = this.e;
        byte b2 = 1;
        switch (b) {
            case 0:
                m31 m31Var = (m31) obj2;
                p99 p99Var = (p99) obj;
                e R = LaunchActivity.R();
                long j = p99Var.g;
                int i3 = zhf.w0;
                if (j == 0) {
                    blb blbVar = (blb) cw6.e0(i3).r.get(p99Var.f);
                    if (blbVar != null) {
                        e = blbVar.activate_animation;
                    }
                } else {
                    e = en.e(i3, j);
                }
                if (e != null && R != null) {
                    j41.b0(R).y(m31Var.a.h, e, z ? new nu(i2, i, R, b2) : null).k(true);
                    break;
                }
                break;
            case 1:
                wu1 wu1Var = (wu1) obj2;
                c99 c99Var = (c99) obj;
                o8 o8Var = wu1Var.p9;
                if (o8Var != null && wu1Var.fragmentView != null && !o8Var.isShowing()) {
                    Activity parentActivity = wu1Var.getParentActivity();
                    Typeface typeface = pm.a;
                    if (parentActivity != null && !parentActivity.isDestroyed() && !parentActivity.isFinishing()) {
                        wu1Var.p9.showAtLocation(wu1Var.E0, 51, i2, i);
                        wu1Var.x8(wu1Var.p9);
                        if (z && c99Var != null) {
                            c99Var.p(true);
                        }
                        pm.i3(new zn1(wu1Var, (byte) 17), 420L);
                        break;
                    }
                }
                break;
            case 2:
                final String str = (String) obj2;
                final hp2 hp2Var = (hp2) obj;
                nie nieVar = new nie();
                nieVar.slug = str;
                final int i4 = this.b;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i4);
                final int i5 = this.c;
                final boolean z2 = this.d;
                connectionsManager.sendRequest(nieVar, new RequestDelegate() { // from class: dz7
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, jxb jxbVar) {
                        pm.h3(new f9a(tLObject, i4, z2, i5, str, hp2Var));
                    }
                });
                break;
            default:
                hba hbaVar = (hba) obj2;
                fac facVar = (fac) obj;
                hbaVar.getMediaDataController().y0(facVar.dialog_id);
                hbaVar.getNotificationCenter().k(21, Integer.valueOf(i2), Integer.valueOf(facVar.id), facVar, Long.valueOf(facVar.dialog_id), 0L, Integer.valueOf(i), Boolean.valueOf(z));
                hbaVar.getNotificationCenter().k(22, Integer.valueOf(i2), Integer.valueOf(facVar.id), facVar, Long.valueOf(facVar.dialog_id), 0L, Integer.valueOf(i), Boolean.valueOf(z));
                hbaVar.c0(i2);
                hbaVar.h0(i2, z);
                break;
        }
    }

    public /* synthetic */ l31(m31 m31Var, p99 p99Var, boolean z, int i, int i2) {
        this.e = m31Var;
        this.f = p99Var;
        this.d = z;
        this.b = i;
        this.c = i2;
    }

    public /* synthetic */ l31(wu1 wu1Var, int i, int i2, boolean z, c99 c99Var) {
        this.e = wu1Var;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.f = c99Var;
    }

    public /* synthetic */ l31(hba hbaVar, fac facVar, int i, int i2, boolean z) {
        this.e = hbaVar;
        this.f = facVar;
        this.b = i;
        this.c = i2;
        this.d = z;
    }
}
