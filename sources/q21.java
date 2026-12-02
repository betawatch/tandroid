// default package

import android.app.Activity;
import android.graphics.Typeface;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q21 implements Runnable {
    public final /* synthetic */ byte a = 3;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ q21(r21 r21Var, o99 o99Var, boolean z, int i, int i2) {
        this.e = r21Var;
        this.f = o99Var;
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
                o99 o99Var = (o99) obj;
                e Q = LaunchActivity.Q();
                long j = o99Var.g;
                int i3 = dgc.t0;
                if (j == 0) {
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) nv6.d0(i3).r.get(o99Var.f);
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
                a99 a99Var = (a99) obj;
                m8 m8Var = ov1Var.i9;
                if (m8Var != null && ov1Var.fragmentView != null && !m8Var.isShowing()) {
                    Activity parentActivity = ov1Var.getParentActivity();
                    Typeface typeface = gl.a;
                    if (parentActivity != null && !parentActivity.isDestroyed() && !parentActivity.isFinishing()) {
                        ov1Var.i9.showAtLocation(ov1Var.A0, 51, i2, i);
                        ov1Var.m8(ov1Var.i9);
                        if (z && a99Var != null) {
                            a99Var.p(true);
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
                        j2b.v(i2, false).b0(tL_starGiftUnique);
                        j2b.v(i2, false).M(dgc.h(i2).e());
                        break;
                    }
                }
                int i4 = i + 1;
                if (i4 < qx7.c.length) {
                    gl.e3(new bp1(i2, i4, str, z), r0[i4]);
                    break;
                }
                break;
            default:
                oca ocaVar = (oca) obj2;
                TLRPC.Message message = (TLRPC.Message) obj;
                ocaVar.getMediaDataController().x0(message.dialog_id);
                ocaVar.getNotificationCenter().k(21, Integer.valueOf(i2), Integer.valueOf(message.id), message, Long.valueOf(message.dialog_id), 0L, Integer.valueOf(i), Boolean.valueOf(z));
                ocaVar.getNotificationCenter().k(22, Integer.valueOf(i2), Integer.valueOf(message.id), message, Long.valueOf(message.dialog_id), 0L, Integer.valueOf(i), Boolean.valueOf(z));
                ocaVar.c0(i2);
                ocaVar.h0(i2, z);
                break;
        }
    }

    public /* synthetic */ q21(ov1 ov1Var, int i, int i2, boolean z, a99 a99Var) {
        this.e = ov1Var;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.f = a99Var;
    }

    public /* synthetic */ q21(oca ocaVar, TLRPC.Message message, int i, int i2, boolean z) {
        this.e = ocaVar;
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
