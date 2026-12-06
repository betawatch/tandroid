// default package

import android.app.Activity;
import android.graphics.Typeface;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class i31 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ i31(j31 j31Var, wb9 wb9Var, boolean z, int i, int i2) {
        this.e = j31Var;
        this.f = wb9Var;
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
        tt ttVar = null;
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
                j31 j31Var = (j31) obj2;
                wb9 wb9Var = (wb9) obj;
                e Q = LaunchActivity.Q();
                long j = wb9Var.g;
                int i3 = uic.t0;
                if (j == 0) {
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) yw6.d0(i3).r.get(wb9Var.f);
                    if (tL_availableReaction != null) {
                        e = tL_availableReaction.activate_animation;
                    }
                } else {
                    e = jm.e(i3, j);
                }
                if (e != null && Q != null) {
                    h41 b0 = h41.b0(Q);
                    int i4 = j31Var.a.h;
                    if (z2) {
                        z = true;
                        ttVar = new tt(i2, i, (Object) Q, (byte) (1 == true ? 1 : 0));
                    } else {
                        z = true;
                    }
                    b0.y(i4, e, ttVar).k(z);
                    break;
                }
                break;
            case 1:
                gw1 gw1Var = (gw1) obj2;
                ib9 ib9Var = (ib9) obj;
                o8 o8Var = gw1Var.i9;
                if (o8Var != null && gw1Var.fragmentView != null && !o8Var.isShowing()) {
                    Activity parentActivity = gw1Var.getParentActivity();
                    Typeface typeface = ul.a;
                    if (parentActivity != null && !parentActivity.isDestroyed() && !parentActivity.isFinishing()) {
                        gw1Var.i9.showAtLocation(gw1Var.A0, 51, i2, i);
                        gw1Var.m8(gw1Var.i9);
                        if (z2 && ib9Var != null) {
                            ib9Var.p(true);
                        }
                        ul.f3(new no1(gw1Var, b2), 420L);
                        break;
                    }
                }
                break;
            case 2:
                TLObject tLObject = (TLObject) obj2;
                String str = (String) obj;
                if (tLObject instanceof TL_stars.TL_payments_uniqueStarGift) {
                    TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject;
                    qh7.s1(i2).k4(tL_payments_uniqueStarGift.users, false);
                    qh7.s1(i2).d4(tL_payments_uniqueStarGift.chats, false);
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
                        x4b.v(i2, false).b0(tL_starGiftUnique);
                        x4b.v(i2, false).M(uic.h(i2).e());
                        break;
                    }
                }
                int i5 = i + 1;
                if (i5 < wz7.c.length) {
                    ul.f3(new tp1(i2, i5, str, z2), r0[i5]);
                    break;
                }
                break;
            default:
                vea veaVar = (vea) obj2;
                TLRPC.Message message = (TLRPC.Message) obj;
                veaVar.getMediaDataController().x0(message.dialog_id);
                veaVar.getNotificationCenter().k(21, Integer.valueOf(i2), Integer.valueOf(message.id), message, Long.valueOf(message.dialog_id), 0L, Integer.valueOf(i), Boolean.valueOf(z2));
                veaVar.getNotificationCenter().k(22, Integer.valueOf(i2), Integer.valueOf(message.id), message, Long.valueOf(message.dialog_id), 0L, Integer.valueOf(i), Boolean.valueOf(z2));
                veaVar.c0(i2);
                veaVar.h0(i2, z2);
                break;
        }
    }

    public /* synthetic */ i31(gw1 gw1Var, int i, int i2, boolean z, ib9 ib9Var) {
        this.e = gw1Var;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.f = ib9Var;
    }

    public /* synthetic */ i31(vea veaVar, TLRPC.Message message, int i, int i2, boolean z) {
        this.e = veaVar;
        this.f = message;
        this.b = i;
        this.c = i2;
        this.d = z;
    }

    public /* synthetic */ i31(TLObject tLObject, int i, boolean z, int i2, String str) {
        this.e = tLObject;
        this.b = i;
        this.d = z;
        this.c = i2;
        this.f = str;
    }
}
