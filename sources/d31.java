// default package

import android.app.Activity;
import android.graphics.Typeface;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d31 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ d31(e31 e31Var, nb9 nb9Var, boolean z, int i, int i2) {
        this.e = e31Var;
        this.f = nb9Var;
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
        ot otVar = null;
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
                e31 e31Var = (e31) obj2;
                nb9 nb9Var = (nb9) obj;
                e Q = LaunchActivity.Q();
                long j = nb9Var.g;
                int i3 = nic.t0;
                if (j == 0) {
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) sw6.d0(i3).r.get(nb9Var.f);
                    if (tL_availableReaction != null) {
                        e = tL_availableReaction.activate_animation;
                    }
                } else {
                    e = em.e(i3, j);
                }
                if (e != null && Q != null) {
                    c41 b0 = c41.b0(Q);
                    int i4 = e31Var.a.h;
                    if (z2) {
                        z = true;
                        otVar = new ot(i2, i, (Object) Q, (byte) (1 == true ? 1 : 0));
                    } else {
                        z = true;
                    }
                    b0.y(i4, e, otVar).k(z);
                    break;
                }
                break;
            case 1:
                bw1 bw1Var = (bw1) obj2;
                za9 za9Var = (za9) obj;
                n8 n8Var = bw1Var.i9;
                if (n8Var != null && bw1Var.fragmentView != null && !n8Var.isShowing()) {
                    Activity parentActivity = bw1Var.getParentActivity();
                    Typeface typeface = pl.a;
                    if (parentActivity != null && !parentActivity.isDestroyed() && !parentActivity.isFinishing()) {
                        bw1Var.i9.showAtLocation(bw1Var.A0, 51, i2, i);
                        bw1Var.m8(bw1Var.i9);
                        if (z2 && za9Var != null) {
                            za9Var.p(true);
                        }
                        pl.f3(new ho1(bw1Var, b2), 420L);
                        break;
                    }
                }
                break;
            case 2:
                TLObject tLObject = (TLObject) obj2;
                String str = (String) obj;
                if (tLObject instanceof TL_stars.TL_payments_uniqueStarGift) {
                    TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject;
                    kh7.s1(i2).k4(tL_payments_uniqueStarGift.users, false);
                    kh7.s1(i2).d4(tL_payments_uniqueStarGift.chats, false);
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
                        o4b.v(i2, false).b0(tL_starGiftUnique);
                        o4b.v(i2, false).M(nic.h(i2).e());
                        break;
                    }
                }
                int i5 = i + 1;
                if (i5 < pz7.c.length) {
                    pl.f3(new np1(i2, i5, str, z2), r0[i5]);
                    break;
                }
                break;
            default:
                kea keaVar = (kea) obj2;
                TLRPC.Message message = (TLRPC.Message) obj;
                keaVar.getMediaDataController().x0(message.dialog_id);
                keaVar.getNotificationCenter().k(21, Integer.valueOf(i2), Integer.valueOf(message.id), message, Long.valueOf(message.dialog_id), 0L, Integer.valueOf(i), Boolean.valueOf(z2));
                keaVar.getNotificationCenter().k(22, Integer.valueOf(i2), Integer.valueOf(message.id), message, Long.valueOf(message.dialog_id), 0L, Integer.valueOf(i), Boolean.valueOf(z2));
                keaVar.c0(i2);
                keaVar.h0(i2, z2);
                break;
        }
    }

    public /* synthetic */ d31(bw1 bw1Var, int i, int i2, boolean z, za9 za9Var) {
        this.e = bw1Var;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.f = za9Var;
    }

    public /* synthetic */ d31(kea keaVar, TLRPC.Message message, int i, int i2, boolean z) {
        this.e = keaVar;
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
