// default package

import android.app.Activity;
import android.graphics.Typeface;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_payments_getUniqueStarGift;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f51 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ f51(int i, int i2, st2 st2Var, String str, boolean z) {
        this.e = str;
        this.b = i;
        this.d = z;
        this.c = i2;
        this.f = st2Var;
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
                g51 g51Var = (g51) obj2;
                pm9 pm9Var = (pm9) obj;
                e R = LaunchActivity.R();
                long j = pm9Var.g;
                int i3 = hwc.w0;
                if (j == 0) {
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) x57.e0(i3).r.get(pm9Var.f);
                    if (tL_availableReaction != null) {
                        e = tL_availableReaction.activate_animation;
                    }
                } else {
                    e = rn.e(i3, j);
                }
                if (e != null && R != null) {
                    d61.b0(R).y(g51Var.a.h, e, z ? new cv(i2, i, R, b2) : null).k(true);
                    break;
                }
                break;
            case 1:
                yx1 yx1Var = (yx1) obj2;
                bm9 bm9Var = (bm9) obj;
                o8 o8Var = yx1Var.o9;
                if (o8Var != null && yx1Var.fragmentView != null && !o8Var.isShowing()) {
                    Activity parentActivity = yx1Var.getParentActivity();
                    Typeface typeface = cn.a;
                    if (parentActivity != null && !parentActivity.isDestroyed() && !parentActivity.isFinishing()) {
                        yx1Var.o9.showAtLocation(yx1Var.E0, 51, i2, i);
                        yx1Var.t8(yx1Var.o9);
                        if (z && bm9Var != null) {
                            bm9Var.p(true);
                        }
                        cn.h3(new hq1(yx1Var, (byte) 23), 420L);
                        break;
                    }
                }
                break;
            case 2:
                final String str = (String) obj2;
                final st2 st2Var = (st2) obj;
                TLMethod_payments_getUniqueStarGift tLMethod_payments_getUniqueStarGift = new TLMethod_payments_getUniqueStarGift();
                tLMethod_payments_getUniqueStarGift.slug = str;
                final int i4 = this.b;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i4);
                final int i5 = this.c;
                final boolean z2 = this.d;
                connectionsManager.sendRequest(tLMethod_payments_getUniqueStarGift, new RequestDelegate() { // from class: h98
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        cn.g3(new aoa(tLObject, i4, z2, i5, str, st2Var));
                    }
                });
                break;
            default:
                eqa eqaVar = (eqa) obj2;
                TLRPC.Message message = (TLRPC.Message) obj;
                eqaVar.getMediaDataController().y0(message.dialog_id);
                eqaVar.getNotificationCenter().k(21, Integer.valueOf(i2), Integer.valueOf(message.id), message, Long.valueOf(message.dialog_id), 0L, Integer.valueOf(i), Boolean.valueOf(z));
                eqaVar.getNotificationCenter().k(22, Integer.valueOf(i2), Integer.valueOf(message.id), message, Long.valueOf(message.dialog_id), 0L, Integer.valueOf(i), Boolean.valueOf(z));
                eqaVar.c0(i2);
                eqaVar.h0(i2, z);
                break;
        }
    }

    public /* synthetic */ f51(g51 g51Var, pm9 pm9Var, boolean z, int i, int i2) {
        this.e = g51Var;
        this.f = pm9Var;
        this.d = z;
        this.b = i;
        this.c = i2;
    }

    public /* synthetic */ f51(yx1 yx1Var, int i, int i2, boolean z, bm9 bm9Var) {
        this.e = yx1Var;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.f = bm9Var;
    }

    public /* synthetic */ f51(eqa eqaVar, TLRPC.Message message, int i, int i2, boolean z) {
        this.e = eqaVar;
        this.f = message;
        this.b = i;
        this.c = i2;
        this.d = z;
    }
}
