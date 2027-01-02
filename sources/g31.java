// default package

import android.app.Activity;
import android.graphics.Typeface;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class g31 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ g31(int i, int i2, lo2 lo2Var, String str, boolean z) {
        this.e = str;
        this.b = i;
        this.d = z;
        this.c = i2;
        this.f = lo2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        dsb e;
        byte b = this.a;
        boolean z = this.d;
        int i = this.c;
        int i2 = this.b;
        Object obj = this.f;
        Object obj2 = this.e;
        byte b2 = 1;
        switch (b) {
            case 0:
                t25 t25Var = (t25) obj2;
                a69 a69Var = (a69) obj;
                e R = LaunchActivity.R();
                long j = a69Var.g;
                int i3 = yhf.w0;
                if (j == 0) {
                    tfb tfbVar = (tfb) ut6.e0(i3).r.get(a69Var.f);
                    if (tfbVar != null) {
                        e = tfbVar.activate_animation;
                    }
                } else {
                    e = en.e(i3, j);
                }
                if (e != null && R != null) {
                    d41.b0(R).y(((h31) t25Var.a).h, e, z ? new nu(i2, i, R, b2) : null).k(true);
                    break;
                }
                break;
            case 1:
                ku1 ku1Var = (ku1) obj2;
                o59 o59Var = (o59) obj;
                o8 o8Var = ku1Var.p9;
                if (o8Var != null && ku1Var.fragmentView != null && !o8Var.isShowing()) {
                    Activity parentActivity = ku1Var.getParentActivity();
                    Typeface typeface = pm.a;
                    if (parentActivity != null && !parentActivity.isDestroyed() && !parentActivity.isFinishing()) {
                        ku1Var.p9.showAtLocation(ku1Var.E0, 51, i2, i);
                        ku1Var.x8(ku1Var.p9);
                        if (z && o59Var != null) {
                            o59Var.p(true);
                        }
                        pm.i3(new sn1(ku1Var, (byte) 17), 420L);
                        break;
                    }
                }
                break;
            case 2:
                final String str = (String) obj2;
                final lo2 lo2Var = (lo2) obj;
                vie vieVar = new vie();
                vieVar.slug = str;
                final int i4 = this.b;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i4);
                final int i5 = this.c;
                final boolean z2 = this.d;
                connectionsManager.sendRequest(vieVar, new RequestDelegate() { // from class: fw7
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, bvb bvbVar) {
                        pm.h3(new t4a(tLObject, i4, z2, i5, str, lo2Var));
                    }
                });
                break;
            default:
                u6a u6aVar = (u6a) obj2;
                a9c a9cVar = (a9c) obj;
                u6aVar.getMediaDataController().y0(a9cVar.dialog_id);
                u6aVar.getNotificationCenter().k(21, Integer.valueOf(i2), Integer.valueOf(a9cVar.id), a9cVar, Long.valueOf(a9cVar.dialog_id), 0L, Integer.valueOf(i), Boolean.valueOf(z));
                u6aVar.getNotificationCenter().k(22, Integer.valueOf(i2), Integer.valueOf(a9cVar.id), a9cVar, Long.valueOf(a9cVar.dialog_id), 0L, Integer.valueOf(i), Boolean.valueOf(z));
                u6aVar.c0(i2);
                u6aVar.h0(i2, z);
                break;
        }
    }

    public /* synthetic */ g31(ku1 ku1Var, int i, int i2, boolean z, o59 o59Var) {
        this.e = ku1Var;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.f = o59Var;
    }

    public /* synthetic */ g31(t25 t25Var, a69 a69Var, boolean z, int i, int i2) {
        this.e = t25Var;
        this.f = a69Var;
        this.d = z;
        this.b = i;
        this.c = i2;
    }

    public /* synthetic */ g31(u6a u6aVar, a9c a9cVar, int i, int i2, boolean z) {
        this.e = u6aVar;
        this.f = a9cVar;
        this.b = i;
        this.c = i2;
        this.d = z;
    }
}
