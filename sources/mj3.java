// default package

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class mj3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ mj3(am3 am3Var, ce ceVar, TLObject tLObject, TLRPC.User user, TLRPC.Chat chat, long j, TLRPC.TL_error tL_error, TLRPC.TL_messages_checkHistoryImportPeer tL_messages_checkHistoryImportPeer) {
        this.a = (byte) 0;
        this.c = am3Var;
        this.d = ceVar;
        this.e = tLObject;
        this.f = user;
        this.h = chat;
        this.b = j;
        this.n = tL_error;
        this.r = tL_messages_checkHistoryImportPeer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.r;
        Object obj2 = this.n;
        Object obj3 = this.h;
        Object obj4 = this.f;
        Object obj5 = this.e;
        Object obj6 = this.d;
        Object obj7 = this.c;
        switch (b) {
            case 0:
                ((am3) obj7).T3((ce) obj6, (TLObject) obj5, (TLRPC.User) obj4, (TLRPC.Chat) obj3, this.b, (TLRPC.TL_error) obj2, (TLRPC.TL_messages_checkHistoryImportPeer) obj);
                break;
            case 1:
                Context context = (Context) obj6;
                ewb ewbVar = (ewb) obj5;
                kj9 kj9Var = new kj9(context, ewbVar, this.b, (byte[]) obj4);
                kj9Var.D0((TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) obj7);
                kj9Var.q1 = new dj9((Runnable) obj3, (m41) obj2, context, ewbVar, (Runnable) obj);
                kj9Var.show();
                break;
            case 2:
                d3b d3bVar = (d3b) obj7;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                CharSequence charSequence = (CharSequence) obj;
                d3bVar.getClass();
                ((u11) obj4).c(false);
                ((ce) obj6).dismiss();
                if (!(((TLObject) obj5) instanceof TLRPC.TL_payments_paymentResult)) {
                    if (tL_error != null) {
                        if (!"BALANCE_TOO_LOW".equalsIgnoreCase(tL_error.text)) {
                            d3bVar.j().g0(tL_error, false);
                            break;
                        } else {
                            new i7b(d3bVar.getContext(), d3bVar.H0, this.b, 16, null, new zpa((Object) d3bVar, (Object) charSequence, (byte) 18), 0L).show();
                            break;
                        }
                    }
                } else {
                    int i = 0;
                    while (i < tL_starGiftUnique.attributes.size()) {
                        if (tL_starGiftUnique.attributes.get(i) instanceof TL_stars.starGiftAttributeOriginalDetails) {
                            tL_starGiftUnique.attributes.remove(i);
                            i--;
                        }
                        i++;
                    }
                    TL_stars.SavedStarGift savedStarGift = d3bVar.z2;
                    d3bVar.l2(tL_starGiftUnique, savedStarGift != null ? savedStarGift.refunded : false, null, null);
                    am.f3(new zpa((Object) d3bVar, (Object) tL_starGiftUnique, (byte) 17));
                    break;
                }
                break;
            case 3:
                hdc hdcVar = (hdc) obj7;
                ca7 ca7Var = (ca7) obj6;
                e31 e31Var = (e31) obj2;
                hdcVar.getClass();
                TLRPC.Message message = ca7Var.k;
                message.translatedToLanguage = (String) obj5;
                message.translatedText = xbc.H0((TLRPC.TL_textWithEntities) obj4, (TLRPC.TL_textWithEntities) obj3);
                hdcVar.getMessagesStorage().a2(e31Var.a, ca7Var.k);
                hdcVar.N.remove(e31Var);
                am.g3((ai8) obj, Math.max(0L, 400 - (System.currentTimeMillis() - this.b)));
                break;
            default:
                ((WalletEngine2) obj7).lambda$prepareSend$53((byte[]) obj6, (String) obj5, this.b, (byte[]) obj4, (byte[]) obj3, (String) obj2, (skc) obj);
                break;
        }
    }

    public /* synthetic */ mj3(d3b d3bVar, u11 u11Var, ce ceVar, TLObject tLObject, TL_stars.TL_starGiftUnique tL_starGiftUnique, TLRPC.TL_error tL_error, long j, CharSequence charSequence) {
        this.a = (byte) 2;
        this.c = d3bVar;
        this.f = u11Var;
        this.d = ceVar;
        this.e = tLObject;
        this.h = tL_starGiftUnique;
        this.n = tL_error;
        this.b = j;
        this.r = charSequence;
    }

    public /* synthetic */ mj3(hdc hdcVar, ca7 ca7Var, String str, TLRPC.TL_textWithEntities tL_textWithEntities, TLRPC.TL_textWithEntities tL_textWithEntities2, e31 e31Var, ai8 ai8Var, long j) {
        this.a = (byte) 3;
        this.c = hdcVar;
        this.d = ca7Var;
        this.e = str;
        this.f = tL_textWithEntities;
        this.h = tL_textWithEntities2;
        this.n = e31Var;
        this.r = ai8Var;
        this.b = j;
    }

    public /* synthetic */ mj3(Object obj, Object obj2, Object obj3, long j, byte[] bArr, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
        this.f = bArr;
        this.h = obj4;
        this.n = obj5;
        this.r = obj6;
    }
}
