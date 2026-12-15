// default package

import android.app.Activity;
import android.graphics.Typeface;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n31 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ n31(o31 o31Var, yd9 yd9Var, boolean z, int i, int i2) {
        this.e = o31Var;
        this.f = yd9Var;
        this.d = z;
        this.b = i;
        this.c = i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x00e7, code lost:
    
        if (android.text.TextUtils.isEmpty(r0) != false) goto L19;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        TLRPC.Document e;
        boolean z;
        byte b = this.a;
        au auVar = null;
        r2 = null;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = null;
        byte b2 = 22;
        boolean z2 = this.d;
        int i = this.c;
        int i2 = this.b;
        Object obj = this.f;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                o31 o31Var = (o31) obj2;
                yd9 yd9Var = (yd9) obj;
                e Q = LaunchActivity.Q();
                long j = yd9Var.g;
                int i3 = glc.t0;
                if (j == 0) {
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) qy6.d0(i3).r.get(yd9Var.f);
                    if (tL_availableReaction != null) {
                        e = tL_availableReaction.activate_animation;
                    }
                } else {
                    e = qm.e(i3, j);
                }
                if (e != null && Q != null) {
                    m41 b0 = m41.b0(Q);
                    int i4 = o31Var.a.h;
                    if (z2) {
                        z = true;
                        auVar = new au(i2, i, (Object) Q, (byte) (1 == true ? 1 : 0));
                    } else {
                        z = true;
                    }
                    b0.y(i4, e, auVar).k(z);
                    break;
                }
                break;
            case 1:
                gw1 gw1Var = (gw1) obj2;
                kd9 kd9Var = (kd9) obj;
                o8 o8Var = gw1Var.i9;
                if (o8Var != null && gw1Var.fragmentView != null && !o8Var.isShowing()) {
                    Activity parentActivity = gw1Var.getParentActivity();
                    Typeface typeface = bm.a;
                    if (parentActivity != null && !parentActivity.isDestroyed() && !parentActivity.isFinishing()) {
                        gw1Var.i9.showAtLocation(gw1Var.A0, 51, i2, i);
                        gw1Var.j8(gw1Var.i9);
                        if (z2 && kd9Var != null) {
                            kd9Var.p(true);
                        }
                        bm.g3(new oo1(gw1Var, b2), 420L);
                        break;
                    }
                }
                break;
            case 2:
                TLObject tLObject = (TLObject) obj2;
                String str = (String) obj;
                if (tLObject instanceof TL_stars.TL_payments_uniqueStarGift) {
                    TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject;
                    mj7.s1(i2).k4(tL_payments_uniqueStarGift.users, false);
                    mj7.s1(i2).d4(tL_payments_uniqueStarGift.chats, false);
                    TL_stars.StarGift starGift = tL_payments_uniqueStarGift.gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                    }
                }
                if (tL_starGiftUnique != null) {
                    String str2 = tL_starGiftUnique.owner_address;
                    if (!z2) {
                        break;
                    } else if (c.b(str2, c.D(i2).y())) {
                        c.D(i2).B().i(tL_starGiftUnique);
                        e7b.v(i2, false).b0(tL_starGiftUnique);
                        e7b.v(i2, false).M(glc.h(i2).e());
                        break;
                    }
                }
                int i5 = i + 1;
                if (i5 < w18.c.length) {
                    bm.g3(new up1(i2, i5, str, z2), r0[i5]);
                    break;
                }
                break;
            default:
                rga rgaVar = (rga) obj2;
                TLRPC.Message message = (TLRPC.Message) obj;
                rgaVar.getMediaDataController().x0(message.dialog_id);
                rgaVar.getNotificationCenter().k(21, Integer.valueOf(i2), Integer.valueOf(message.id), message, Long.valueOf(message.dialog_id), 0L, Integer.valueOf(i), Boolean.valueOf(z2));
                rgaVar.getNotificationCenter().k(22, Integer.valueOf(i2), Integer.valueOf(message.id), message, Long.valueOf(message.dialog_id), 0L, Integer.valueOf(i), Boolean.valueOf(z2));
                rgaVar.c0(i2);
                rgaVar.h0(i2, z2);
                break;
        }
    }

    public /* synthetic */ n31(gw1 gw1Var, int i, int i2, boolean z, kd9 kd9Var) {
        this.e = gw1Var;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.f = kd9Var;
    }

    public /* synthetic */ n31(rga rgaVar, TLRPC.Message message, int i, int i2, boolean z) {
        this.e = rgaVar;
        this.f = message;
        this.b = i;
        this.c = i2;
        this.d = z;
    }

    public /* synthetic */ n31(TLObject tLObject, int i, boolean z, int i2, String str) {
        this.e = tLObject;
        this.b = i;
        this.d = z;
        this.c = i2;
        this.f = str;
    }
}
