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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class oec implements qmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ oec(Object obj, long j, TLObject tLObject, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = tLObject;
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [boolean] */
    @Override // qmc
    public final void a(Object obj) {
        ?? r0;
        byte b = this.a;
        boolean z = true;
        long j = this.b;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                afc afcVar = (afc) obj3;
                xa7 xa7Var = (xa7) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                TLRPC.Message message = xa7Var.k;
                message.summaryText = tL_textWithEntities;
                if (tL_textWithEntities == null) {
                    message.summarizedOpen = false;
                }
                afcVar.getMessagesStorage().b2(j, xa7Var.k);
                ov7.f(afcVar.currentAccount).k(ov7.O1, xa7Var, Boolean.TRUE);
                break;
            case 1:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj3;
                Long l = (Long) obj;
                bm.r((w93) obj2);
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
                nm3 nm3Var = ((kl3) obj3).b;
                Boolean bool = nm3Var.H.bot_participant;
                if (bool != null && bool.booleanValue()) {
                    nm3Var.getMessagesController().k(this.b, nm3Var.getMessagesController().X1(Long.valueOf(nm3Var.I)), null, nm3Var, false, runnable, new oe(runnable, (byte) 12));
                    break;
                } else {
                    runnable.run();
                    break;
                }
                break;
            case 3:
                c05 c05Var = (c05) obj3;
                c05Var.d(j).c = (ArrayList) obj;
                c05Var.f(j, (TL_payments.TL_StarGiftAuctionState) obj2);
                break;
            case 4:
                ((qmc) obj2).a(j == ((n95) obj3).l() ? (w85) obj : null);
                break;
            case 5:
                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj2;
                ((cj7) obj3).run();
                if (!((Boolean) obj).booleanValue()) {
                    a18.g(j);
                    a18.s(2131749479, tL_messageActionStarGiftOnchainOffer.gift);
                    break;
                }
                break;
            case 6:
                String str = (String) obj2;
                s18.x((TL_stars.TL_starGiftUnique) obj3, ((Boolean) obj).booleanValue() ? fi6.a0(null, null, 2131749471, str, s18.n(j)) : fi6.a0(null, null, 2131749551, str), null);
                break;
            case 7:
                RectF rectF = ProfileActivity.s7;
                ((ProfileActivity) obj3).G2((Context) obj2, j, (TL_payments.connectedBotStarRef) obj);
                break;
            default:
                p4b p4bVar = (p4b) obj3;
                ij7 ij7Var = (ij7) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus != null && tL_premium_boostsStatus.level < ij7Var.n4.g2.f()) {
                    ji1 G0 = ij7Var.G0();
                    long j2 = this.b;
                    G0.b(j2, tL_premium_boostsStatus, new qec((Object) p4bVar, (Object) tL_premium_boostsStatus, j2, (Object) ij7Var, (byte) 8));
                    break;
                } else {
                    p4bVar.b2.setLoading(false);
                    p4bVar.x2(true);
                    break;
                }
        }
    }

    public /* synthetic */ oec(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
