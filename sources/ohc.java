// default package

import android.content.Context;
import android.graphics.RectF;
import android.os.SystemClock;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ohc implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ohc(Object obj, long j, TLObject tLObject, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = tLObject;
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [boolean] */
    @Override // cqc
    public final void a(Object obj) {
        ?? r0;
        byte b = this.a;
        boolean z = true;
        long j = this.b;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                bic bicVar = (bic) obj3;
                fc7 fc7Var = (fc7) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                TLRPC.Message message = fc7Var.k;
                message.summaryText = tL_textWithEntities;
                if (tL_textWithEntities == null) {
                    message.summarizedOpen = false;
                }
                bicVar.getMessagesStorage().c2(j, fc7Var.k);
                xw7.f(bicVar.currentAccount).k(xw7.O1, fc7Var, Boolean.TRUE);
                break;
            case 1:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj3;
                Long l = (Long) obj;
                bm.r((r93) obj2);
                if (!dataSettingsActivity.W && System.currentTimeMillis() - j <= 120) {
                    z = false;
                }
                dataSettingsActivity.W = z;
                dataSettingsActivity.Y = l.longValue();
                dataSettingsActivity.X = false;
                if (dataSettingsActivity.a != null && (r0 = dataSettingsActivity.s) >= 0) {
                    dataSettingsActivity.t0(r0 == true ? 1 : 0);
                    break;
                }
                break;
            case 2:
                Runnable runnable = (Runnable) obj;
                ((de) obj2).r(150L);
                om3 om3Var = ((kl3) obj3).b;
                Boolean bool = om3Var.H.bot_participant;
                if (bool != null && bool.booleanValue()) {
                    om3Var.getMessagesController().k(this.b, om3Var.getMessagesController().Z1(Long.valueOf(om3Var.I)), null, om3Var, false, runnable, new oe(runnable, (byte) 12));
                    break;
                } else {
                    runnable.run();
                    break;
                }
                break;
            case 3:
                l05 l05Var = (l05) obj3;
                l05Var.d(j).c = (ArrayList) obj;
                l05Var.f(j, (TL_payments.TL_StarGiftAuctionState) obj2);
                break;
            case 4:
                ((cqc) obj2).a(j == ((y95) obj3).l() ? (j95) obj : null);
                break;
            case 5:
                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj2;
                ((ki7) obj3).run();
                if (!((Boolean) obj).booleanValue()) {
                    t28.g(j);
                    t28.s(2131749442, tL_messageActionStarGiftOnchainOffer.gift);
                    break;
                }
                break;
            case 6:
                String str = (String) obj2;
                l38.x((TL_stars.TL_starGiftUnique) obj3, ((Boolean) obj).booleanValue() ? wi6.a0(null, null, 2131749434, str, l38.n(j)) : wi6.a0(null, null, 2131749514, str), null);
                break;
            case 7:
                RectF rectF = ProfileActivity.g7;
                ((ProfileActivity) obj3).I2((Context) obj2, j, (TL_payments.connectedBotStarRef) obj);
                break;
            case 8:
                o6b o6bVar = (o6b) obj3;
                pk7 pk7Var = (pk7) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus != null && tL_premium_boostsStatus.level < pk7Var.n4.m2.f()) {
                    gi1 G0 = pk7Var.G0();
                    long j2 = this.b;
                    G0.b(j2, tL_premium_boostsStatus, new qhc((Object) o6bVar, (Object) tL_premium_boostsStatus, j2, (Object) pk7Var, (byte) 8));
                    break;
                } else {
                    o6bVar.b2.setLoading(false);
                    o6bVar.E2(true);
                    break;
                }
            default:
                wjb wjbVar = (wjb) obj3;
                etc etcVar = (etc) obj2;
                ArrayList arrayList = (ArrayList) obj;
                if (!wjbVar.i && wjbVar.q == etcVar) {
                    StringBuilder sb = new StringBuilder("Dictation: captions: ");
                    sb.append(arrayList.size());
                    sb.append(" chunks kept, read in ");
                    sb.append(SystemClock.elapsedRealtime() - j);
                    nu9.s(" ms", sb);
                    wjbVar.r = arrayList;
                    wjbVar.s = true;
                    wjbVar.a();
                    wjbVar.o();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ohc(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
