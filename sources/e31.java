// default package

import android.app.Activity;
import android.graphics.Typeface;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e31 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ e31(f31 f31Var, l79 l79Var, boolean z, int i, int i2) {
        this.e = f31Var;
        this.f = l79Var;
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
                f31 f31Var = (f31) obj2;
                l79 l79Var = (l79) obj;
                e Q = LaunchActivity.Q();
                long j = l79Var.g;
                int i3 = aec.t0;
                if (j == 0) {
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) iu6.d0(i3).r.get(l79Var.f);
                    if (tL_availableReaction != null) {
                        e = tL_availableReaction.activate_animation;
                    }
                } else {
                    e = wm.e(i3, j);
                }
                if (e != null && Q != null) {
                    d41.b0(Q).y(f31Var.a.h, e, z ? new bu(i2, i, Q, b2) : null).k(true);
                    break;
                }
                break;
            case 1:
                zv1 zv1Var = (zv1) obj2;
                x69 x69Var = (x69) obj;
                m8 m8Var = zv1Var.h9;
                if (m8Var != null && zv1Var.fragmentView != null && !m8Var.isShowing()) {
                    Activity parentActivity = zv1Var.getParentActivity();
                    Typeface typeface = hm.a;
                    if (parentActivity != null && !parentActivity.isDestroyed() && !parentActivity.isFinishing()) {
                        zv1Var.h9.showAtLocation(zv1Var.A0, 51, i2, i);
                        zv1Var.n8(zv1Var.h9);
                        if (z && x69Var != null) {
                            x69Var.p(true);
                        }
                        hm.d3(new go1(zv1Var, (byte) 16), 420L);
                        break;
                    }
                }
                break;
            case 2:
                TLObject tLObject = (TLObject) obj2;
                String str = (String) obj;
                if (tLObject instanceof TL_stars.TL_payments_uniqueStarGift) {
                    TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject;
                    ye7.t1(i2).k4(tL_payments_uniqueStarGift.users, false);
                    ye7.t1(i2).d4(tL_payments_uniqueStarGift.chats, false);
                    TL_stars.StarGift starGift = tL_payments_uniqueStarGift.gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                    }
                }
                if (tL_starGiftUnique != null) {
                    String str2 = tL_starGiftUnique.owner_address;
                    if (!z) {
                        break;
                    } else if (c.b(str2, c.C(i2).x())) {
                        c.C(i2).A().i(tL_starGiftUnique);
                        e0b.v(i2, false).b0(tL_starGiftUnique);
                        e0b.v(i2, false).M(aec.h(i2).e());
                        break;
                    }
                }
                int i4 = i + 1;
                if (i4 < nv7.c.length) {
                    hm.d3(new np1(i2, i4, str, z), r0[i4]);
                    break;
                }
                break;
            default:
                jaa jaaVar = (jaa) obj2;
                TLRPC.Message message = (TLRPC.Message) obj;
                jaaVar.getMediaDataController().x0(message.dialog_id);
                jaaVar.getNotificationCenter().k(21, Integer.valueOf(i2), Integer.valueOf(message.id), message, Long.valueOf(message.dialog_id), 0L, Integer.valueOf(i), Boolean.valueOf(z));
                jaaVar.getNotificationCenter().k(22, Integer.valueOf(i2), Integer.valueOf(message.id), message, Long.valueOf(message.dialog_id), 0L, Integer.valueOf(i), Boolean.valueOf(z));
                jaaVar.c0(i2);
                jaaVar.h0(i2, z);
                break;
        }
    }

    public /* synthetic */ e31(zv1 zv1Var, int i, int i2, boolean z, x69 x69Var) {
        this.e = zv1Var;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.f = x69Var;
    }

    public /* synthetic */ e31(jaa jaaVar, TLRPC.Message message, int i, int i2, boolean z) {
        this.e = jaaVar;
        this.f = message;
        this.b = i;
        this.c = i2;
        this.d = z;
    }

    public /* synthetic */ e31(TLObject tLObject, int i, boolean z, int i2, String str) {
        this.e = tLObject;
        this.b = i;
        this.d = z;
        this.c = i2;
        this.f = str;
    }
}
