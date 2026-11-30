// default package

import android.app.Activity;
import android.graphics.Typeface;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f21 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ f21(g21 g21Var, k89 k89Var, boolean z, int i, int i2) {
        this.e = g21Var;
        this.f = k89Var;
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
                g21 g21Var = (g21) obj2;
                k89 k89Var = (k89) obj;
                e Q = LaunchActivity.Q();
                long j = k89Var.g;
                int i3 = wec.t0;
                if (j == 0) {
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) qu6.d0(i3).r.get(k89Var.f);
                    if (tL_availableReaction != null) {
                        e = tL_availableReaction.activate_animation;
                    }
                } else {
                    e = wl.e(i3, j);
                }
                if (e != null && Q != null) {
                    e31.b0(Q).y(g21Var.a.h, e, z ? new at(i2, i, Q, b2) : null).k(true);
                    break;
                }
                break;
            case 1:
                cv1 cv1Var = (cv1) obj2;
                w79 w79Var = (w79) obj;
                m8 m8Var = cv1Var.i9;
                if (m8Var != null && cv1Var.fragmentView != null && !m8Var.isShowing()) {
                    Activity parentActivity = cv1Var.getParentActivity();
                    Typeface typeface = hl.a;
                    if (parentActivity != null && !parentActivity.isDestroyed() && !parentActivity.isFinishing()) {
                        cv1Var.i9.showAtLocation(cv1Var.A0, 51, i2, i);
                        cv1Var.l8(cv1Var.i9);
                        if (z && w79Var != null) {
                            w79Var.p(true);
                        }
                        hl.e3(new in1(cv1Var, (byte) 16), 420L);
                        break;
                    }
                }
                break;
            case 2:
                TLObject tLObject = (TLObject) obj2;
                String str = (String) obj;
                if (tLObject instanceof TL_stars.TL_payments_uniqueStarGift) {
                    TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject;
                    ef7.s1(i2).j4(tL_payments_uniqueStarGift.users, false);
                    ef7.s1(i2).c4(tL_payments_uniqueStarGift.chats, false);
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
                        e1b.v(i2, false).b0(tL_starGiftUnique);
                        e1b.v(i2, false).M(wec.h(i2).e());
                        break;
                    }
                }
                int i4 = i + 1;
                if (i4 < lw7.c.length) {
                    hl.e3(new po1(i2, i4, str, z), r0[i4]);
                    break;
                }
                break;
            default:
                kba kbaVar = (kba) obj2;
                TLRPC.Message message = (TLRPC.Message) obj;
                kbaVar.getMediaDataController().x0(message.dialog_id);
                kbaVar.getNotificationCenter().k(21, Integer.valueOf(i2), Integer.valueOf(message.id), message, Long.valueOf(message.dialog_id), 0L, Integer.valueOf(i), Boolean.valueOf(z));
                kbaVar.getNotificationCenter().k(22, Integer.valueOf(i2), Integer.valueOf(message.id), message, Long.valueOf(message.dialog_id), 0L, Integer.valueOf(i), Boolean.valueOf(z));
                kbaVar.c0(i2);
                kbaVar.h0(i2, z);
                break;
        }
    }

    public /* synthetic */ f21(cv1 cv1Var, int i, int i2, boolean z, w79 w79Var) {
        this.e = cv1Var;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.f = w79Var;
    }

    public /* synthetic */ f21(kba kbaVar, TLRPC.Message message, int i, int i2, boolean z) {
        this.e = kbaVar;
        this.f = message;
        this.b = i;
        this.c = i2;
        this.d = z;
    }

    public /* synthetic */ f21(TLObject tLObject, int i, boolean z, int i2, String str) {
        this.e = tLObject;
        this.b = i;
        this.d = z;
        this.c = i2;
        this.f = str;
    }
}
