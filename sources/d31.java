// default package

import android.app.Activity;
import android.graphics.Typeface;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d31 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ d31(e31 e31Var, ga9 ga9Var, boolean z, int i, int i2) {
        this.e = e31Var;
        this.f = ga9Var;
        this.d = z;
        this.b = i;
        this.c = i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x00e4, code lost:
    
        if (android.text.TextUtils.isEmpty(r0) != false) goto L19;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        TLRPC.Document e;
        byte b = this.a;
        r2 = null;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = null;
        boolean z = this.d;
        int i = this.c;
        int i2 = this.b;
        Object obj = this.f;
        Object obj2 = this.e;
        byte b2 = 1;
        switch (b) {
            case 0:
                e31 e31Var = (e31) obj2;
                ga9 ga9Var = (ga9) obj;
                e Q = LaunchActivity.Q();
                long j = ga9Var.g;
                int i3 = ygc.t0;
                if (j == 0) {
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) iw6.d0(i3).r.get(ga9Var.f);
                    if (tL_availableReaction != null) {
                        e = tL_availableReaction.activate_animation;
                    }
                } else {
                    e = em.e(i3, j);
                }
                if (e != null && Q != null) {
                    c41.b0(Q).y(e31Var.a.h, e, z ? new ot(i2, i, Q, b2) : null).k(true);
                    break;
                }
                break;
            case 1:
                cw1 cw1Var = (cw1) obj2;
                s99 s99Var = (s99) obj;
                m8 m8Var = cw1Var.i9;
                if (m8Var != null && cw1Var.fragmentView != null && !m8Var.isShowing()) {
                    Activity parentActivity = cw1Var.getParentActivity();
                    Typeface typeface = pl.a;
                    if (parentActivity != null && !parentActivity.isDestroyed() && !parentActivity.isFinishing()) {
                        cw1Var.i9.showAtLocation(cw1Var.A0, 51, i2, i);
                        cw1Var.m8(cw1Var.i9);
                        if (z && s99Var != null) {
                            s99Var.p(true);
                        }
                        pl.f3(new no1(cw1Var, (byte) 20), 420L);
                        break;
                    }
                }
                break;
            case 2:
                TLObject tLObject = (TLObject) obj2;
                String str = (String) obj;
                if (tLObject instanceof TL_stars.TL_payments_uniqueStarGift) {
                    TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject;
                    ah7.s1(i2).k4(tL_payments_uniqueStarGift.users, false);
                    ah7.s1(i2).d4(tL_payments_uniqueStarGift.chats, false);
                    TL_stars.StarGift starGift = tL_payments_uniqueStarGift.gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                    }
                }
                if (tL_starGiftUnique != null) {
                    String str2 = tL_starGiftUnique.owner_address;
                    if (!z) {
                        break;
                    } else if (c.b(str2, c.D(i2).y())) {
                        c.D(i2).B().i(tL_starGiftUnique);
                        c3b.v(i2, false).b0(tL_starGiftUnique);
                        c3b.v(i2, false).M(ygc.h(i2).e());
                        break;
                    }
                }
                int i4 = i + 1;
                if (i4 < gy7.c.length) {
                    pl.f3(new pp1(i2, i4, str, z), r0[i4]);
                    break;
                }
                break;
            default:
                dda ddaVar = (dda) obj2;
                TLRPC.Message message = (TLRPC.Message) obj;
                ddaVar.getMediaDataController().x0(message.dialog_id);
                ddaVar.getNotificationCenter().k(21, Integer.valueOf(i2), Integer.valueOf(message.id), message, Long.valueOf(message.dialog_id), 0L, Integer.valueOf(i), Boolean.valueOf(z));
                ddaVar.getNotificationCenter().k(22, Integer.valueOf(i2), Integer.valueOf(message.id), message, Long.valueOf(message.dialog_id), 0L, Integer.valueOf(i), Boolean.valueOf(z));
                ddaVar.c0(i2);
                ddaVar.h0(i2, z);
                break;
        }
    }

    public /* synthetic */ d31(cw1 cw1Var, int i, int i2, boolean z, s99 s99Var) {
        this.e = cw1Var;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.f = s99Var;
    }

    public /* synthetic */ d31(dda ddaVar, TLRPC.Message message, int i, int i2, boolean z) {
        this.e = ddaVar;
        this.f = message;
        this.b = i;
        this.c = i2;
        this.d = z;
    }

    public /* synthetic */ d31(TLObject tLObject, int i, boolean z, int i2, String str) {
        this.e = tLObject;
        this.b = i;
        this.d = z;
        this.c = i2;
        this.f = str;
    }
}
