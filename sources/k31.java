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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k31 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ k31(int i, int i2, ir2 ir2Var, String str, boolean z) {
        this.e = str;
        this.b = i;
        this.d = z;
        this.c = i2;
        this.f = ir2Var;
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
                l31 l31Var = (l31) obj2;
                vf9 vf9Var = (vf9) obj;
                e R = LaunchActivity.R();
                long j = vf9Var.g;
                int i3 = znc.t0;
                if (j == 0) {
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) uz6.e0(i3).r.get(vf9Var.f);
                    if (tL_availableReaction != null) {
                        e = tL_availableReaction.activate_animation;
                    }
                } else {
                    e = qm.e(i3, j);
                }
                if (e != null && R != null) {
                    j41.b0(R).y(l31Var.a.h, e, z ? new au(i2, i, R, b2) : null).k(true);
                    break;
                }
                break;
            case 1:
                zv1 zv1Var = (zv1) obj2;
                hf9 hf9Var = (hf9) obj;
                o8 o8Var = zv1Var.k9;
                if (o8Var != null && zv1Var.fragmentView != null && !o8Var.isShowing()) {
                    Activity parentActivity = zv1Var.getParentActivity();
                    Typeface typeface = bm.a;
                    if (parentActivity != null && !parentActivity.isDestroyed() && !parentActivity.isFinishing()) {
                        zv1Var.k9.showAtLocation(zv1Var.B0, 51, i2, i);
                        zv1Var.l8(zv1Var.k9);
                        if (z && hf9Var != null) {
                            hf9Var.p(true);
                        }
                        bm.h3(new ko1(zv1Var, (byte) 23), 420L);
                        break;
                    }
                }
                break;
            case 2:
                final String str = (String) obj2;
                final ir2 ir2Var = (ir2) obj;
                TLMethod_payments_getUniqueStarGift tLMethod_payments_getUniqueStarGift = new TLMethod_payments_getUniqueStarGift();
                tLMethod_payments_getUniqueStarGift.slug = str;
                final int i4 = this.b;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i4);
                final int i5 = this.c;
                final boolean z2 = this.d;
                connectionsManager.sendRequest(tLMethod_payments_getUniqueStarGift, new RequestDelegate() { // from class: u28
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        bm.g3(new kga(tLObject, i4, z2, i5, str, ir2Var));
                    }
                });
                break;
            default:
                pia piaVar = (pia) obj2;
                TLRPC.Message message = (TLRPC.Message) obj;
                piaVar.getMediaDataController().y0(message.dialog_id);
                piaVar.getNotificationCenter().k(21, Integer.valueOf(i2), Integer.valueOf(message.id), message, Long.valueOf(message.dialog_id), 0L, Integer.valueOf(i), Boolean.valueOf(z));
                piaVar.getNotificationCenter().k(22, Integer.valueOf(i2), Integer.valueOf(message.id), message, Long.valueOf(message.dialog_id), 0L, Integer.valueOf(i), Boolean.valueOf(z));
                piaVar.c0(i2);
                piaVar.h0(i2, z);
                break;
        }
    }

    public /* synthetic */ k31(l31 l31Var, vf9 vf9Var, boolean z, int i, int i2) {
        this.e = l31Var;
        this.f = vf9Var;
        this.d = z;
        this.b = i;
        this.c = i2;
    }

    public /* synthetic */ k31(zv1 zv1Var, int i, int i2, boolean z, hf9 hf9Var) {
        this.e = zv1Var;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.f = hf9Var;
    }

    public /* synthetic */ k31(pia piaVar, TLRPC.Message message, int i, int i2, boolean z) {
        this.e = piaVar;
        this.f = message;
        this.b = i;
        this.c = i2;
        this.d = z;
    }
}
