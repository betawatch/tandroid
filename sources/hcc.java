// default package

import android.content.Context;
import android.graphics.RectF;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class hcc implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ hcc(Object obj, long j, TLObject tLObject, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = tLObject;
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [boolean] */
    @Override // mkc
    public final void a(Object obj) {
        ?? r0;
        byte b = this.a;
        boolean z = true;
        long j = this.b;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                tcc tccVar = (tcc) obj3;
                k97 k97Var = (k97) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                TLRPC.Message message = k97Var.k;
                message.summaryText = tL_textWithEntities;
                if (tL_textWithEntities == null) {
                    message.summarizedOpen = false;
                }
                tccVar.getMessagesStorage().a2(j, k97Var.k);
                yt7.f(tccVar.currentAccount).k(yt7.O1, k97Var, Boolean.TRUE);
                break;
            case 1:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj3;
                Long l = (Long) obj;
                ul.r((f93) obj2);
                if (!dataSettingsActivity.W && System.currentTimeMillis() - j <= 120) {
                    z = false;
                }
                dataSettingsActivity.W = z;
                dataSettingsActivity.Y = l.longValue();
                dataSettingsActivity.X = false;
                if (dataSettingsActivity.a != null && (r0 = dataSettingsActivity.s) >= 0) {
                    dataSettingsActivity.s0(r0 == true ? 1 : 0);
                    break;
                }
                break;
            case 2:
                Runnable runnable = (Runnable) obj;
                ((wd) obj2).t(150L);
                xl3 xl3Var = ((uk3) obj3).b;
                Boolean bool = xl3Var.H.bot_participant;
                if (bool != null && bool.booleanValue()) {
                    xl3Var.getMessagesController().k(this.b, xl3Var.getMessagesController().X1(Long.valueOf(xl3Var.I)), null, xl3Var, false, runnable, new he(runnable, (byte) 12));
                    break;
                } else {
                    runnable.run();
                    break;
                }
                break;
            case 3:
                mz4 mz4Var = (mz4) obj3;
                mz4Var.d(j).c = (ArrayList) obj;
                mz4Var.f(j, (TL_payments.TL_StarGiftAuctionState) obj2);
                break;
            case 4:
                ((mkc) obj2).a(j == ((s75) obj3).l() ? (b75) obj : null);
                break;
            case 5:
                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj2;
                ((ci7) obj3).run();
                if (!((Boolean) obj).booleanValue()) {
                    jz7.g(j);
                    jz7.s(2131749505, tL_messageActionStarGiftOnchainOffer.gift);
                    break;
                }
                break;
            case 6:
                String str = (String) obj2;
                wz7.w((TL_stars.TL_starGiftUnique) obj3, ((Boolean) obj).booleanValue() ? fg6.a0(null, null, 2131749497, str, wz7.m(j)) : fg6.a0(null, null, 2131749574, str));
                break;
            case 7:
                RectF rectF = ProfileActivity.s7;
                ((ProfileActivity) obj3).F2((Context) obj2, j, (TL_payments.connectedBotStarRef) obj);
                break;
            default:
                m2b m2bVar = (m2b) obj3;
                qh7 qh7Var = (qh7) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus != null && tL_premium_boostsStatus.level < qh7Var.n4.i2.f()) {
                    ei1 G0 = qh7Var.G0();
                    long j2 = this.b;
                    G0.b(j2, tL_premium_boostsStatus, new jcc((Object) m2bVar, (Object) tL_premium_boostsStatus, j2, (Object) qh7Var, (byte) 8));
                    break;
                } else {
                    m2bVar.b2.setLoading(false);
                    m2bVar.v2(true);
                    break;
                }
        }
    }

    public /* synthetic */ hcc(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
