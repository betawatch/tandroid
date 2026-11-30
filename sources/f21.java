// default package

import android.app.Activity;
import android.graphics.Typeface;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f21 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ f21(g21 g21Var, e79 e79Var, boolean z, int i, int i2) {
        this.e = g21Var;
        this.f = e79Var;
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
                e79 e79Var = (e79) obj;
                e Q = LaunchActivity.Q();
                long j = e79Var.g;
                int i3 = pdc.t0;
                if (j == 0) {
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) ot6.d0(i3).r.get(e79Var.f);
                    if (tL_availableReaction != null) {
                        e = tL_availableReaction.activate_animation;
                    }
                } else {
                    e = vl.e(i3, j);
                }
                if (e != null && Q != null) {
                    e31.b0(Q).y(g21Var.a.h, e, z ? new at(i2, i, Q, b2) : null).k(true);
                    break;
                }
                break;
            case 1:
                cv1 cv1Var = (cv1) obj2;
                q69 q69Var = (q69) obj;
                m8 m8Var = cv1Var.h9;
                if (m8Var != null && cv1Var.fragmentView != null && !m8Var.isShowing()) {
                    Activity parentActivity = cv1Var.getParentActivity();
                    Typeface typeface = gl.a;
                    if (parentActivity != null && !parentActivity.isDestroyed() && !parentActivity.isFinishing()) {
                        cv1Var.h9.showAtLocation(cv1Var.A0, 51, i2, i);
                        cv1Var.m8(cv1Var.h9);
                        if (z && q69Var != null) {
                            q69Var.p(true);
                        }
                        gl.e3(new in1(cv1Var, (byte) 16), 420L);
                        break;
                    }
                }
                break;
            case 2:
                TLObject tLObject = (TLObject) obj2;
                String str = (String) obj;
                if (tLObject instanceof TL_stars.TL_payments_uniqueStarGift) {
                    TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject;
                    ce7.s1(i2).j4(tL_payments_uniqueStarGift.users, false);
                    ce7.s1(i2).c4(tL_payments_uniqueStarGift.chats, false);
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
                        wza.v(i2, false).b0(tL_starGiftUnique);
                        wza.v(i2, false).M(pdc.h(i2).e());
                        break;
                    }
                }
                int i4 = i + 1;
                if (i4 < ev7.c.length) {
                    gl.e3(new po1(i2, i4, str, z), r0[i4]);
                    break;
                }
                break;
            default:
                eaa eaaVar = (eaa) obj2;
                TLRPC.Message message = (TLRPC.Message) obj;
                eaaVar.getMediaDataController().x0(message.dialog_id);
                eaaVar.getNotificationCenter().k(21, Integer.valueOf(i2), Integer.valueOf(message.id), message, Long.valueOf(message.dialog_id), 0L, Integer.valueOf(i), Boolean.valueOf(z));
                eaaVar.getNotificationCenter().k(22, Integer.valueOf(i2), Integer.valueOf(message.id), message, Long.valueOf(message.dialog_id), 0L, Integer.valueOf(i), Boolean.valueOf(z));
                eaaVar.c0(i2);
                eaaVar.h0(i2, z);
                break;
        }
    }

    public /* synthetic */ f21(cv1 cv1Var, int i, int i2, boolean z, q69 q69Var) {
        this.e = cv1Var;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.f = q69Var;
    }

    public /* synthetic */ f21(eaa eaaVar, TLRPC.Message message, int i, int i2, boolean z) {
        this.e = eaaVar;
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
