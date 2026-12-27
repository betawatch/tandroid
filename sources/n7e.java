// default package

import android.content.Context;
import android.graphics.RectF;
import android.os.SystemClock;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class n7e implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ n7e(Object obj, long j, TLObject tLObject, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = tLObject;
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [boolean] */
    @Override // ege
    public final void a(Object obj) {
        ?? r0;
        byte b = this.a;
        boolean z = true;
        long j = this.b;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                z7e z7eVar = (z7e) obj3;
                hh7 hh7Var = (hh7) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                TLRPC.Message message = hh7Var.k;
                message.summaryText = tL_textWithEntities;
                if (tL_textWithEntities == null) {
                    message.summarizedOpen = false;
                }
                z7eVar.getMessagesStorage().d2(j, hh7Var.k);
                q28.f(z7eVar.currentAccount).k(q28.O1, hh7Var, Boolean.TRUE);
                break;
            case 1:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj3;
                Long l = (Long) obj;
                an.r((xb3) obj2);
                if (!dataSettingsActivity.Z && System.currentTimeMillis() - j <= 120) {
                    z = false;
                }
                dataSettingsActivity.Z = z;
                dataSettingsActivity.b0 = l.longValue();
                dataSettingsActivity.a0 = false;
                if (dataSettingsActivity.a != null && (r0 = dataSettingsActivity.s) >= 0) {
                    dataSettingsActivity.A0(r0 == true ? 1 : 0);
                    break;
                }
                break;
            case 2:
                Runnable runnable = (Runnable) obj;
                ((df) obj2).r(150L);
                yp3 yp3Var = ((vo3) obj3).b;
                Boolean bool = yp3Var.K.bot_participant;
                if (bool != null && bool.booleanValue()) {
                    yp3Var.getMessagesController().k(this.b, yp3Var.getMessagesController().b2(Long.valueOf(yp3Var.L)), null, yp3Var, false, runnable, new pf(runnable, (byte) 12));
                    break;
                } else {
                    runnable.run();
                    break;
                }
                break;
            case 3:
                g55 g55Var = (g55) obj3;
                g55Var.d(j).c = (ArrayList) obj;
                g55Var.f(j, (TL_payments.TL_StarGiftAuctionState) obj2);
                break;
            case 4:
                ((ege) obj2).a(j == ((ff5) obj3).l() ? (qe5) obj : null);
                break;
            case 5:
                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj2;
                ((cn7) obj3).run();
                if (!((Boolean) obj).booleanValue()) {
                    e88.g(j);
                    e88.s(2131749412, tL_messageActionStarGiftOnchainOffer.gift);
                    break;
                }
                break;
            case 6:
                String str = (String) obj2;
                w88.x((TL_stars.TL_starGiftUnique) obj3, ((Boolean) obj).booleanValue() ? oo6.a0(null, null, 2131749404, str, w88.n(j)) : oo6.a0(null, null, 2131749484, str), null);
                break;
            case 7:
                RectF rectF = ProfileActivity.o7;
                ((ProfileActivity) obj3).R2((Context) obj2, j, (c1c) obj);
                break;
            case 8:
                hdb hdbVar = (hdb) obj3;
                wp7 wp7Var = (wp7) obj2;
                goc gocVar = (goc) obj;
                if (gocVar != null && gocVar.level < wp7Var.r4.n2.f()) {
                    uj1 I0 = wp7Var.I0();
                    long j2 = this.b;
                    I0.b(j2, gocVar, new p7e((Object) hdbVar, (Object) gocVar, j2, (Object) wp7Var, (byte) 8));
                    break;
                } else {
                    hdbVar.e2.setLoading(false);
                    hdbVar.E2(true);
                    break;
                }
            default:
                kqb kqbVar = (kqb) obj3;
                dke dkeVar = (dke) obj2;
                ArrayList arrayList = (ArrayList) obj;
                if (!kqbVar.i && kqbVar.q == dkeVar) {
                    StringBuilder sb = new StringBuilder("Dictation: captions: ");
                    sb.append(arrayList.size());
                    sb.append(" chunks kept, read in ");
                    sb.append(SystemClock.elapsedRealtime() - j);
                    dd9.r(" ms", sb);
                    kqbVar.r = arrayList;
                    kqbVar.s = true;
                    kqbVar.a();
                    kqbVar.o();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ n7e(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
