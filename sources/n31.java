// default package

import android.app.Activity;
import android.graphics.Typeface;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class n31 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ n31(o31 o31Var, sc9 sc9Var, boolean z, int i, int i2) {
        this.e = o31Var;
        this.f = sc9Var;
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
        zt ztVar = null;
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
                sc9 sc9Var = (sc9) obj;
                e Q = LaunchActivity.Q();
                long j = sc9Var.g;
                int i3 = djc.t0;
                if (j == 0) {
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) rx6.d0(i3).r.get(sc9Var.f);
                    if (tL_availableReaction != null) {
                        e = tL_availableReaction.activate_animation;
                    }
                } else {
                    e = pm.e(i3, j);
                }
                if (e != null && Q != null) {
                    m41 b0 = m41.b0(Q);
                    int i4 = o31Var.a.h;
                    if (z2) {
                        z = true;
                        ztVar = new zt(i2, i, (Object) Q, (byte) (1 == true ? 1 : 0));
                    } else {
                        z = true;
                    }
                    b0.y(i4, e, ztVar).k(z);
                    break;
                }
                break;
            case 1:
                hw1 hw1Var = (hw1) obj2;
                ec9 ec9Var = (ec9) obj;
                o8 o8Var = hw1Var.i9;
                if (o8Var != null && hw1Var.fragmentView != null && !o8Var.isShowing()) {
                    Activity parentActivity = hw1Var.getParentActivity();
                    Typeface typeface = am.a;
                    if (parentActivity != null && !parentActivity.isDestroyed() && !parentActivity.isFinishing()) {
                        hw1Var.i9.showAtLocation(hw1Var.A0, 51, i2, i);
                        hw1Var.n8(hw1Var.i9);
                        if (z2 && ec9Var != null) {
                            ec9Var.p(true);
                        }
                        am.g3(new po1(hw1Var, b2), 420L);
                        break;
                    }
                }
                break;
            case 2:
                TLObject tLObject = (TLObject) obj2;
                String str = (String) obj;
                if (tLObject instanceof TL_stars.TL_payments_uniqueStarGift) {
                    TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject;
                    li7.s1(i2).k4(tL_payments_uniqueStarGift.users, false);
                    li7.s1(i2).d4(tL_payments_uniqueStarGift.chats, false);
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
                        o5b.v(i2, false).b0(tL_starGiftUnique);
                        o5b.v(i2, false).M(djc.h(i2).e());
                        break;
                    }
                }
                int i5 = i + 1;
                if (i5 < q08.c.length) {
                    am.g3(new vp1(i2, i5, str, z2), r0[i5]);
                    break;
                }
                break;
            default:
                ifa ifaVar = (ifa) obj2;
                TLRPC.Message message = (TLRPC.Message) obj;
                ifaVar.getMediaDataController().x0(message.dialog_id);
                ifaVar.getNotificationCenter().k(21, Integer.valueOf(i2), Integer.valueOf(message.id), message, Long.valueOf(message.dialog_id), 0L, Integer.valueOf(i), Boolean.valueOf(z2));
                ifaVar.getNotificationCenter().k(22, Integer.valueOf(i2), Integer.valueOf(message.id), message, Long.valueOf(message.dialog_id), 0L, Integer.valueOf(i), Boolean.valueOf(z2));
                ifaVar.c0(i2);
                ifaVar.h0(i2, z2);
                break;
        }
    }

    public /* synthetic */ n31(hw1 hw1Var, int i, int i2, boolean z, ec9 ec9Var) {
        this.e = hw1Var;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.f = ec9Var;
    }

    public /* synthetic */ n31(ifa ifaVar, TLRPC.Message message, int i, int i2, boolean z) {
        this.e = ifaVar;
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
