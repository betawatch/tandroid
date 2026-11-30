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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g7c implements gfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ g7c(Object obj, long j, TLObject tLObject, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = tLObject;
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [boolean] */
    @Override // gfc
    public final void a(Object obj) {
        ?? r0;
        byte b = this.a;
        boolean z = true;
        long j = this.b;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                r7c r7cVar = (r7c) obj3;
                y57 y57Var = (y57) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                TLRPC.Message message = y57Var.k;
                message.summaryText = tL_textWithEntities;
                if (tL_textWithEntities == null) {
                    message.summarizedOpen = false;
                }
                r7cVar.getMessagesStorage().Z1(j, y57Var.k);
                ep7.f(r7cVar.currentAccount).k(ep7.M1, y57Var, Boolean.TRUE);
                break;
            case 1:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj3;
                Long l = (Long) obj;
                gl.r((k73) obj2);
                if (!dataSettingsActivity.W && System.currentTimeMillis() - j <= 120) {
                    z = false;
                }
                dataSettingsActivity.W = z;
                dataSettingsActivity.Y = l.longValue();
                dataSettingsActivity.X = false;
                if (dataSettingsActivity.a != null && (r0 = dataSettingsActivity.s) >= 0) {
                    dataSettingsActivity.q0(r0 == true ? 1 : 0);
                    break;
                }
                break;
            case 2:
                Runnable runnable = (Runnable) obj;
                ((hd) obj2).q(150L);
                dk3 dk3Var = ((zi3) obj3).b;
                Boolean bool = dk3Var.H.bot_participant;
                if (bool != null && bool.booleanValue()) {
                    dk3Var.getMessagesController().k(this.b, dk3Var.getMessagesController().X1(Long.valueOf(dk3Var.I)), null, dk3Var, false, runnable, new sd(runnable, (byte) 12));
                    break;
                } else {
                    runnable.run();
                    break;
                }
                break;
            case 3:
                lw4 lw4Var = (lw4) obj3;
                lw4Var.d(j).c = (ArrayList) obj;
                lw4Var.f(j, (TL_payments.TL_StarGiftAuctionState) obj2);
                break;
            case 4:
                ((gfc) obj2).a(j == ((h45) obj3).l() ? (z35) obj : null);
                break;
            case 5:
                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj2;
                ((oe7) obj3).run();
                if (!((Boolean) obj).booleanValue()) {
                    qu7.g(j);
                    qu7.s(2131749504, tL_messageActionStarGiftOnchainOffer.gift);
                    break;
                }
                break;
            case 6:
                String str = (String) obj2;
                ev7.v((TL_stars.TL_starGiftUnique) obj3, ((Boolean) obj).booleanValue() ? sc6.a0(null, null, 2131749496, str, ev7.l(j)) : sc6.a0(null, null, 2131749573, str));
                break;
            case 7:
                RectF rectF = ProfileActivity.Z6;
                ((ProfileActivity) obj3).u2((Context) obj2, j, (TL_payments.connectedBotStarRef) obj);
                break;
            default:
                kxa kxaVar = (kxa) obj3;
                ce7 ce7Var = (ce7) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus != null && tL_premium_boostsStatus.level < ce7Var.l4.f2.f()) {
                    zg1 G0 = ce7Var.G0();
                    long j2 = this.b;
                    G0.b(j2, tL_premium_boostsStatus, new i7c((Object) kxaVar, (Object) tL_premium_boostsStatus, j2, (Object) ce7Var, (byte) 8));
                    break;
                } else {
                    kxaVar.f2.setLoading(false);
                    kxaVar.B2(true);
                    break;
                }
        }
    }

    public /* synthetic */ g7c(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
