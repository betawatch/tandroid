// default package

import android.app.Activity;
import android.graphics.Typeface;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q21 implements Runnable {
    public final /* synthetic */ byte a = 3;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ q21(r21 r21Var, m99 m99Var, boolean z, int i, int i2) {
        this.e = r21Var;
        this.f = m99Var;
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
                r21 r21Var = (r21) obj2;
                m99 m99Var = (m99) obj;
                e Q = LaunchActivity.Q();
                long j = m99Var.g;
                int i3 = bgc.t0;
                if (j == 0) {
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) ov6.d0(i3).r.get(m99Var.f);
                    if (tL_availableReaction != null) {
                        e = tL_availableReaction.activate_animation;
                    }
                } else {
                    e = vl.e(i3, j);
                }
                if (e != null && Q != null) {
                    p31.b0(Q).y(r21Var.a.h, e, z ? new zs(i2, i, Q, b2) : null).k(true);
                    break;
                }
                break;
            case 1:
                ov1 ov1Var = (ov1) obj2;
                y89 y89Var = (y89) obj;
                m8 m8Var = ov1Var.i9;
                if (m8Var != null && ov1Var.fragmentView != null && !m8Var.isShowing()) {
                    Activity parentActivity = ov1Var.getParentActivity();
                    Typeface typeface = gl.a;
                    if (parentActivity != null && !parentActivity.isDestroyed() && !parentActivity.isFinishing()) {
                        ov1Var.i9.showAtLocation(ov1Var.A0, 51, i2, i);
                        ov1Var.l8(ov1Var.i9);
                        if (z && y89Var != null) {
                            y89Var.p(true);
                        }
                        gl.e3(new un1(ov1Var, (byte) 16), 420L);
                        break;
                    }
                }
                break;
            case 2:
                TLObject tLObject = (TLObject) obj2;
                String str = (String) obj;
                if (tLObject instanceof TL_stars.TL_payments_uniqueStarGift) {
                    TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject;
                    fg7.s1(i2).j4(tL_payments_uniqueStarGift.users, false);
                    fg7.s1(i2).c4(tL_payments_uniqueStarGift.chats, false);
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
                        i2b.v(i2, false).b0(tL_starGiftUnique);
                        i2b.v(i2, false).M(bgc.h(i2).e());
                        break;
                    }
                }
                int i4 = i + 1;
                if (i4 < px7.c.length) {
                    gl.e3(new bp1(i2, i4, str, z), r0[i4]);
                    break;
                }
                break;
            default:
                nca ncaVar = (nca) obj2;
                TLRPC.Message message = (TLRPC.Message) obj;
                ncaVar.getMediaDataController().x0(message.dialog_id);
                ncaVar.getNotificationCenter().k(21, Integer.valueOf(i2), Integer.valueOf(message.id), message, Long.valueOf(message.dialog_id), 0L, Integer.valueOf(i), Boolean.valueOf(z));
                ncaVar.getNotificationCenter().k(22, Integer.valueOf(i2), Integer.valueOf(message.id), message, Long.valueOf(message.dialog_id), 0L, Integer.valueOf(i), Boolean.valueOf(z));
                ncaVar.c0(i2);
                ncaVar.h0(i2, z);
                break;
        }
    }

    public /* synthetic */ q21(ov1 ov1Var, int i, int i2, boolean z, y89 y89Var) {
        this.e = ov1Var;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.f = y89Var;
    }

    public /* synthetic */ q21(nca ncaVar, TLRPC.Message message, int i, int i2, boolean z) {
        this.e = ncaVar;
        this.f = message;
        this.b = i;
        this.c = i2;
        this.d = z;
    }

    public /* synthetic */ q21(TLObject tLObject, int i, boolean z, int i2, String str) {
        this.e = tLObject;
        this.b = i;
        this.d = z;
        this.c = i2;
        this.f = str;
    }
}
