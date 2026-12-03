// default package

import android.app.Activity;
import android.graphics.Typeface;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class c31 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ c31(d31 d31Var, fa9 fa9Var, boolean z, int i, int i2) {
        this.e = d31Var;
        this.f = fa9Var;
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
                fa9 fa9Var = (fa9) obj;
                e Q = LaunchActivity.Q();
                long j = fa9Var.g;
                int i3 = ygc.t0;
                if (j == 0) {
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) hw6.d0(i3).r.get(fa9Var.f);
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
                r99 r99Var = (r99) obj;
                m8 m8Var = bw1Var.i9;
                if (m8Var != null && bw1Var.fragmentView != null && !m8Var.isShowing()) {
                    Activity parentActivity = bw1Var.getParentActivity();
                    Typeface typeface = ol.a;
                    if (parentActivity != null && !parentActivity.isDestroyed() && !parentActivity.isFinishing()) {
                        bw1Var.i9.showAtLocation(bw1Var.A0, 51, i2, i);
                        bw1Var.m8(bw1Var.i9);
                        if (z && r99Var != null) {
                            r99Var.p(true);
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
                    zg7.s1(i2).i4(tL_payments_uniqueStarGift.users, false);
                    zg7.s1(i2).b4(tL_payments_uniqueStarGift.chats, false);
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
                    ol.e3(new op1(i2, i4, str, z), r0[i4]);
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

    public /* synthetic */ c31(bw1 bw1Var, int i, int i2, boolean z, r99 r99Var) {
        this.e = bw1Var;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.f = r99Var;
    }

    public /* synthetic */ c31(dda ddaVar, TLRPC.Message message, int i, int i2, boolean z) {
        this.e = ddaVar;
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
