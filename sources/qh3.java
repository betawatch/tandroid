// default package

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qh3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ qh3(gk3 gk3Var, id idVar, TLObject tLObject, TLRPC.User user, TLRPC.Chat chat, long j, TLRPC.TL_error tL_error, TLRPC.TL_messages_checkHistoryImportPeer tL_messages_checkHistoryImportPeer) {
        this.a = (byte) 0;
        this.c = gk3Var;
        this.d = idVar;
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
                ((gk3) obj7).R3((id) obj6, (TLObject) obj5, (TLRPC.User) obj4, (TLRPC.Chat) obj3, this.b, (TLRPC.TL_error) obj2, (TLRPC.TL_messages_checkHistoryImportPeer) obj);
                break;
            case 1:
                Context context = (Context) obj6;
                trb trbVar = (trb) obj5;
                ef9 ef9Var = new ef9(context, trbVar, this.b, (byte[]) obj4);
                ef9Var.J0((TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) obj7);
                ef9Var.u1 = new ye9((Runnable) obj3, (e31) obj2, context, trbVar, (Runnable) obj);
                ef9Var.show();
                break;
            case 2:
                sya syaVar = (sya) obj7;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                CharSequence charSequence = (CharSequence) obj;
                syaVar.getClass();
                ((m01) obj4).c(false);
                ((id) obj6).dismiss();
                if (!(((TLObject) obj5) instanceof TLRPC.TL_payments_paymentResult)) {
                    if (tL_error != null) {
                        if (!"BALANCE_TOO_LOW".equalsIgnoreCase(tL_error.text)) {
                            syaVar.j().g0(tL_error, false);
                            break;
                        } else {
                            new x2b(syaVar.getContext(), syaVar.J0, this.b, 16, null, new yaa((Object) syaVar, (Object) charSequence, (byte) 24), 0L).show();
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
                    TL_stars.SavedStarGift savedStarGift = syaVar.A2;
                    syaVar.p2(tL_starGiftUnique, savedStarGift != null ? savedStarGift.refunded : false, null, null);
                    hl.d3(new yaa((Object) syaVar, (Object) tL_starGiftUnique, (byte) 23));
                    break;
                }
                break;
            case 3:
                y8c y8cVar = (y8c) obj7;
                a77 a77Var = (a77) obj6;
                w11 w11Var = (w11) obj2;
                y8cVar.getClass();
                TLRPC.Message message = a77Var.k;
                message.translatedToLanguage = (String) obj5;
                message.translatedText = p7c.M0((TLRPC.TL_textWithEntities) obj4, (TLRPC.TL_textWithEntities) obj3);
                y8cVar.getMessagesStorage().Z1(w11Var.a, a77Var.k);
                y8cVar.M.remove(w11Var);
                hl.e3((ud8) obj, Math.max(0L, 400 - (System.currentTimeMillis() - this.b)));
                break;
            default:
                ((WalletEngine2) obj7).lambda$prepareSend$53((byte[]) obj6, (String) obj5, this.b, (byte[]) obj4, (byte[]) obj3, (String) obj2, (igc) obj);
                break;
        }
    }

    public /* synthetic */ qh3(sya syaVar, m01 m01Var, id idVar, TLObject tLObject, TL_stars.TL_starGiftUnique tL_starGiftUnique, TLRPC.TL_error tL_error, long j, CharSequence charSequence) {
        this.a = (byte) 2;
        this.c = syaVar;
        this.f = m01Var;
        this.d = idVar;
        this.e = tLObject;
        this.h = tL_starGiftUnique;
        this.n = tL_error;
        this.b = j;
        this.r = charSequence;
    }

    public /* synthetic */ qh3(y8c y8cVar, a77 a77Var, String str, TLRPC.TL_textWithEntities tL_textWithEntities, TLRPC.TL_textWithEntities tL_textWithEntities2, w11 w11Var, ud8 ud8Var, long j) {
        this.a = (byte) 3;
        this.c = y8cVar;
        this.d = a77Var;
        this.e = str;
        this.f = tL_textWithEntities;
        this.h = tL_textWithEntities2;
        this.n = w11Var;
        this.r = ud8Var;
        this.b = j;
    }

    public /* synthetic */ qh3(Object obj, Object obj2, Object obj3, long j, byte[] bArr, Object obj4, Object obj5, Object obj6, byte b) {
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
