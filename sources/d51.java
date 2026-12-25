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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class d51 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ d51(int i, int i2, qt2 qt2Var, String str, boolean z) {
        this.e = str;
        this.b = i;
        this.d = z;
        this.c = i2;
        this.f = qt2Var;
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
                e51 e51Var = (e51) obj2;
                pl9 pl9Var = (pl9) obj;
                e R = LaunchActivity.R();
                long j = pl9Var.g;
                int i3 = yuc.w0;
                if (j == 0) {
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) i57.e0(i3).r.get(pl9Var.f);
                    if (tL_availableReaction != null) {
                        e = tL_availableReaction.activate_animation;
                    }
                } else {
                    e = rn.e(i3, j);
                }
                if (e != null && R != null) {
                    b61.b0(R).y(e51Var.a.h, e, z ? new cv(i2, i, R, b2) : null).k(true);
                    break;
                }
                break;
            case 1:
                wx1 wx1Var = (wx1) obj2;
                bl9 bl9Var = (bl9) obj;
                o8 o8Var = wx1Var.o9;
                if (o8Var != null && wx1Var.fragmentView != null && !o8Var.isShowing()) {
                    Activity parentActivity = wx1Var.getParentActivity();
                    Typeface typeface = cn.a;
                    if (parentActivity != null && !parentActivity.isDestroyed() && !parentActivity.isFinishing()) {
                        wx1Var.o9.showAtLocation(wx1Var.E0, 51, i2, i);
                        wx1Var.u8(wx1Var.o9);
                        if (z && bl9Var != null) {
                            bl9Var.p(true);
                        }
                        cn.h3(new fq1(wx1Var, (byte) 23), 420L);
                        break;
                    }
                }
                break;
            case 2:
                final String str = (String) obj2;
                final qt2 qt2Var = (qt2) obj;
                TLMethod_payments_getUniqueStarGift tLMethod_payments_getUniqueStarGift = new TLMethod_payments_getUniqueStarGift();
                tLMethod_payments_getUniqueStarGift.slug = str;
                final int i4 = this.b;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i4);
                final int i5 = this.c;
                final boolean z2 = this.d;
                connectionsManager.sendRequest(tLMethod_payments_getUniqueStarGift, new RequestDelegate() { // from class: k88
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        cn.g3(new ana(tLObject, i4, z2, i5, str, qt2Var));
                    }
                });
                break;
            default:
                epa epaVar = (epa) obj2;
                TLRPC.Message message = (TLRPC.Message) obj;
                epaVar.getMediaDataController().y0(message.dialog_id);
                epaVar.getNotificationCenter().k(21, Integer.valueOf(i2), Integer.valueOf(message.id), message, Long.valueOf(message.dialog_id), 0L, Integer.valueOf(i), Boolean.valueOf(z));
                epaVar.getNotificationCenter().k(22, Integer.valueOf(i2), Integer.valueOf(message.id), message, Long.valueOf(message.dialog_id), 0L, Integer.valueOf(i), Boolean.valueOf(z));
                epaVar.c0(i2);
                epaVar.h0(i2, z);
                break;
        }
    }

    public /* synthetic */ d51(e51 e51Var, pl9 pl9Var, boolean z, int i, int i2) {
        this.e = e51Var;
        this.f = pl9Var;
        this.d = z;
        this.b = i;
        this.c = i2;
    }

    public /* synthetic */ d51(wx1 wx1Var, int i, int i2, boolean z, bl9 bl9Var) {
        this.e = wx1Var;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.f = bl9Var;
    }

    public /* synthetic */ d51(epa epaVar, TLRPC.Message message, int i, int i2, boolean z) {
        this.e = epaVar;
        this.f = message;
        this.b = i;
        this.c = i2;
        this.d = z;
    }
}
