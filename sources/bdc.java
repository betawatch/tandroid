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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class bdc implements glc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ bdc(Object obj, long j, TLObject tLObject, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = tLObject;
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [boolean] */
    @Override // glc
    public final void a(Object obj) {
        ?? r0;
        byte b = this.a;
        boolean z = true;
        long j = this.b;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                ndc ndcVar = (ndc) obj3;
                pa7 pa7Var = (pa7) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                TLRPC.Message message = pa7Var.k;
                message.summaryText = tL_textWithEntities;
                if (tL_textWithEntities == null) {
                    message.summarizedOpen = false;
                }
                ndcVar.getMessagesStorage().a2(j, pa7Var.k);
                dv7.f(ndcVar.currentAccount).k(dv7.O1, pa7Var, Boolean.TRUE);
                break;
            case 1:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj3;
                Long l = (Long) obj;
                bm.r((k93) obj2);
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
                ((de) obj2).r(150L);
                bm3 bm3Var = ((yk3) obj3).b;
                Boolean bool = bm3Var.H.bot_participant;
                if (bool != null && bool.booleanValue()) {
                    bm3Var.getMessagesController().k(this.b, bm3Var.getMessagesController().X1(Long.valueOf(bm3Var.I)), null, bm3Var, false, runnable, new oe(runnable, (byte) 12));
                    break;
                } else {
                    runnable.run();
                    break;
                }
                break;
            case 3:
                qz4 qz4Var = (qz4) obj3;
                qz4Var.d(j).c = (ArrayList) obj;
                qz4Var.f(j, (TL_payments.TL_StarGiftAuctionState) obj2);
                break;
            case 4:
                ((glc) obj2).a(j == ((x85) obj3).l() ? (h85) obj : null);
                break;
            case 5:
                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj2;
                ((sj7) obj3).run();
                if (!((Boolean) obj).booleanValue()) {
                    o08.g(j);
                    o08.s(2131749496, tL_messageActionStarGiftOnchainOffer.gift);
                    break;
                }
                break;
            case 6:
                String str = (String) obj2;
                b18.w((TL_stars.TL_starGiftUnique) obj3, ((Boolean) obj).booleanValue() ? kh6.a0(null, null, 2131749488, str, b18.m(j)) : kh6.a0(null, null, 2131749565, str));
                break;
            case 7:
                RectF rectF = ProfileActivity.s7;
                ((ProfileActivity) obj3).F2((Context) obj2, j, (TL_payments.connectedBotStarRef) obj);
                break;
            default:
                h3b h3bVar = (h3b) obj3;
                xi7 xi7Var = (xi7) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus != null && tL_premium_boostsStatus.level < xi7Var.n4.i2.f()) {
                    ii1 G0 = xi7Var.G0();
                    long j2 = this.b;
                    G0.b(j2, tL_premium_boostsStatus, new ddc((Object) h3bVar, (Object) tL_premium_boostsStatus, j2, (Object) xi7Var, (byte) 8));
                    break;
                } else {
                    h3bVar.b2.setLoading(false);
                    h3bVar.w2(true);
                    break;
                }
        }
    }

    public /* synthetic */ bdc(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
