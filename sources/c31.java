// default package

import android.app.Activity;
import android.graphics.Typeface;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c31 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ c31(d31 d31Var, ea9 ea9Var, boolean z, int i, int i2) {
        this.e = d31Var;
        this.f = ea9Var;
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
                d31 d31Var = (d31) obj2;
                ea9 ea9Var = (ea9) obj;
                e Q = LaunchActivity.Q();
                long j = ea9Var.g;
                int i3 = xgc.t0;
                if (j == 0) {
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) gw6.d0(i3).r.get(ea9Var.f);
                    if (tL_availableReaction != null) {
                        e = tL_availableReaction.activate_animation;
                    }
                } else {
                    e = dm.e(i3, j);
                }
                if (e != null && Q != null) {
                    b41.b0(Q).y(d31Var.a.h, e, z ? new nt(i2, i, Q, b2) : null).k(true);
                    break;
                }
                break;
            case 1:
                bw1 bw1Var = (bw1) obj2;
                q99 q99Var = (q99) obj;
                m8 m8Var = bw1Var.i9;
                if (m8Var != null && bw1Var.fragmentView != null && !m8Var.isShowing()) {
                    Activity parentActivity = bw1Var.getParentActivity();
                    Typeface typeface = ol.a;
                    if (parentActivity != null && !parentActivity.isDestroyed() && !parentActivity.isFinishing()) {
                        bw1Var.i9.showAtLocation(bw1Var.A0, 51, i2, i);
                        bw1Var.m8(bw1Var.i9);
                        if (z && q99Var != null) {
                            q99Var.p(true);
                        }
                        ol.e3(new ho1(bw1Var, (byte) 16), 420L);
                        break;
                    }
                }
                break;
            case 2:
                TLObject tLObject = (TLObject) obj2;
                String str = (String) obj;
                if (tLObject instanceof TL_stars.TL_payments_uniqueStarGift) {
                    TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject;
                    yg7.s1(i2).i4(tL_payments_uniqueStarGift.users, false);
                    yg7.s1(i2).b4(tL_payments_uniqueStarGift.chats, false);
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
                        b3b.v(i2, false).b0(tL_starGiftUnique);
                        b3b.v(i2, false).M(xgc.h(i2).e());
                        break;
                    }
                }
                int i4 = i + 1;
                if (i4 < fy7.c.length) {
                    ol.e3(new op1(i2, i4, str, z), r0[i4]);
                    break;
                }
                break;
            default:
                cda cdaVar = (cda) obj2;
                TLRPC.Message message = (TLRPC.Message) obj;
                cdaVar.getMediaDataController().x0(message.dialog_id);
                cdaVar.getNotificationCenter().k(21, Integer.valueOf(i2), Integer.valueOf(message.id), message, Long.valueOf(message.dialog_id), 0L, Integer.valueOf(i), Boolean.valueOf(z));
                cdaVar.getNotificationCenter().k(22, Integer.valueOf(i2), Integer.valueOf(message.id), message, Long.valueOf(message.dialog_id), 0L, Integer.valueOf(i), Boolean.valueOf(z));
                cdaVar.c0(i2);
                cdaVar.h0(i2, z);
                break;
        }
    }

    public /* synthetic */ c31(bw1 bw1Var, int i, int i2, boolean z, q99 q99Var) {
        this.e = bw1Var;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.f = q99Var;
    }

    public /* synthetic */ c31(cda cdaVar, TLRPC.Message message, int i, int i2, boolean z) {
        this.e = cdaVar;
        this.f = message;
        this.b = i;
        this.c = i2;
        this.d = z;
    }

    public /* synthetic */ c31(TLObject tLObject, int i, boolean z, int i2, String str) {
        this.e = tLObject;
        this.b = i;
        this.d = z;
        this.c = i2;
        this.f = str;
    }
}
