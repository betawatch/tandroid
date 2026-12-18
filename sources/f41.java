// default package

import android.app.Activity;
import android.graphics.Typeface;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f41 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ f41(g41 g41Var, vk9 vk9Var, boolean z, int i, int i2) {
        this.e = g41Var;
        this.f = vk9Var;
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
        cu cuVar = null;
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
                g41 g41Var = (g41) obj2;
                vk9 vk9Var = (vk9) obj;
                e Q = LaunchActivity.Q();
                long j = vk9Var.g;
                int i3 = ztc.w0;
                if (j == 0) {
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) l47.d0(i3).r.get(vk9Var.f);
                    if (tL_availableReaction != null) {
                        e = tL_availableReaction.activate_animation;
                    }
                } else {
                    e = rm.e(i3, j);
                }
                if (e != null && Q != null) {
                    d51 b0 = d51.b0(Q);
                    int i4 = g41Var.a.h;
                    if (z2) {
                        z = true;
                        cuVar = new cu(i2, i, (Object) Q, (byte) (1 == true ? 1 : 0));
                    } else {
                        z = true;
                    }
                    b0.y(i4, e, cuVar).k(z);
                    break;
                }
                break;
            case 1:
                zw1 zw1Var = (zw1) obj2;
                hk9 hk9Var = (hk9) obj;
                o8 o8Var = zw1Var.m9;
                if (o8Var != null && zw1Var.fragmentView != null && !o8Var.isShowing()) {
                    Activity parentActivity = zw1Var.getParentActivity();
                    Typeface typeface = cm.a;
                    if (parentActivity != null && !parentActivity.isDestroyed() && !parentActivity.isFinishing()) {
                        zw1Var.m9.showAtLocation(zw1Var.D0, 51, i2, i);
                        zw1Var.q8(zw1Var.m9);
                        if (z2 && hk9Var != null) {
                            hk9Var.p(true);
                        }
                        cm.g3(new jp1(zw1Var, b2), 420L);
                        break;
                    }
                }
                break;
            case 2:
                TLObject tLObject = (TLObject) obj2;
                String str = (String) obj;
                if (tLObject instanceof TL_stars.TL_payments_uniqueStarGift) {
                    TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject;
                    ep7.s1(i2).k4(tL_payments_uniqueStarGift.users, false);
                    ep7.s1(i2).d4(tL_payments_uniqueStarGift.chats, false);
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
                        afb.v(i2, false).b0(tL_starGiftUnique);
                        afb.v(i2, false).M(ztc.h(i2).e());
                        break;
                    }
                }
                int i5 = i + 1;
                if (i5 < j88.c.length) {
                    cm.g3(new pq1(i2, i5, str, z2), r0[i5]);
                    break;
                }
                break;
            default:
                noa noaVar = (noa) obj2;
                TLRPC.Message message = (TLRPC.Message) obj;
                noaVar.getMediaDataController().x0(message.dialog_id);
                noaVar.getNotificationCenter().k(21, Integer.valueOf(i2), Integer.valueOf(message.id), message, Long.valueOf(message.dialog_id), 0L, Integer.valueOf(i), Boolean.valueOf(z2));
                noaVar.getNotificationCenter().k(22, Integer.valueOf(i2), Integer.valueOf(message.id), message, Long.valueOf(message.dialog_id), 0L, Integer.valueOf(i), Boolean.valueOf(z2));
                noaVar.c0(i2);
                noaVar.h0(i2, z2);
                break;
        }
    }

    public /* synthetic */ f41(zw1 zw1Var, int i, int i2, boolean z, hk9 hk9Var) {
        this.e = zw1Var;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.f = hk9Var;
    }

    public /* synthetic */ f41(noa noaVar, TLRPC.Message message, int i, int i2, boolean z) {
        this.e = noaVar;
        this.f = message;
        this.b = i;
        this.c = i2;
        this.d = z;
    }

    public /* synthetic */ f41(TLObject tLObject, int i, boolean z, int i2, String str) {
        this.e = tLObject;
        this.b = i;
        this.d = z;
        this.c = i2;
        this.f = str;
    }
}
