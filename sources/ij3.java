// default package

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ij3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ ij3(xl3 xl3Var, wd wdVar, TLObject tLObject, TLRPC.User user, TLRPC.Chat chat, long j, TLRPC.TL_error tL_error, TLRPC.TL_messages_checkHistoryImportPeer tL_messages_checkHistoryImportPeer) {
        this.a = (byte) 0;
        this.c = xl3Var;
        this.d = wdVar;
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
                ((xl3) obj7).S3((wd) obj6, (TLObject) obj5, (TLRPC.User) obj4, (TLRPC.Chat) obj3, this.b, (TLRPC.TL_error) obj2, (TLRPC.TL_messages_checkHistoryImportPeer) obj);
                break;
            case 1:
                Context context = (Context) obj6;
                nvb nvbVar = (nvb) obj5;
                oi9 oi9Var = new oi9(context, nvbVar, this.b, (byte[]) obj4);
                oi9Var.D0((TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) obj7);
                oi9Var.q1 = new ii9((Runnable) obj3, (h41) obj2, context, nvbVar, (Runnable) obj);
                oi9Var.show();
                break;
            case 2:
                m2b m2bVar = (m2b) obj7;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                CharSequence charSequence = (CharSequence) obj;
                m2bVar.getClass();
                ((p11) obj4).c(false);
                ((wd) obj6).dismiss();
                if (!(((TLObject) obj5) instanceof TLRPC.TL_payments_paymentResult)) {
                    if (tL_error != null) {
                        if (!"BALANCE_TOO_LOW".equalsIgnoreCase(tL_error.text)) {
                            m2bVar.j().g0(tL_error, false);
                            break;
                        } else {
                            new q6b(m2bVar.getContext(), m2bVar.H0, this.b, 16, null, new yza((Object) m2bVar, (Object) charSequence, (byte) 6), 0L).show();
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
                    TL_stars.SavedStarGift savedStarGift = m2bVar.w2;
                    m2bVar.j2(tL_starGiftUnique, savedStarGift != null ? savedStarGift.refunded : false, null, null);
                    ul.e3(new yza((Object) m2bVar, (Object) tL_starGiftUnique, (byte) 5));
                    break;
                }
                break;
            case 3:
                tcc tccVar = (tcc) obj7;
                k97 k97Var = (k97) obj6;
                z21 z21Var = (z21) obj2;
                tccVar.getClass();
                TLRPC.Message message = k97Var.k;
                message.translatedToLanguage = (String) obj5;
                message.translatedText = jbc.H0((TLRPC.TL_textWithEntities) obj4, (TLRPC.TL_textWithEntities) obj3);
                tccVar.getMessagesStorage().a2(z21Var.a, k97Var.k);
                tccVar.N.remove(z21Var);
                ul.f3((eh8) obj, Math.max(0L, 400 - (System.currentTimeMillis() - this.b)));
                break;
            default:
                ((WalletEngine2) obj7).lambda$prepareSend$53((byte[]) obj6, (String) obj5, this.b, (byte[]) obj4, (byte[]) obj3, (String) obj2, (hkc) obj);
                break;
        }
    }

    public /* synthetic */ ij3(m2b m2bVar, p11 p11Var, wd wdVar, TLObject tLObject, TL_stars.TL_starGiftUnique tL_starGiftUnique, TLRPC.TL_error tL_error, long j, CharSequence charSequence) {
        this.a = (byte) 2;
        this.c = m2bVar;
        this.f = p11Var;
        this.d = wdVar;
        this.e = tLObject;
        this.h = tL_starGiftUnique;
        this.n = tL_error;
        this.b = j;
        this.r = charSequence;
    }

    public /* synthetic */ ij3(tcc tccVar, k97 k97Var, String str, TLRPC.TL_textWithEntities tL_textWithEntities, TLRPC.TL_textWithEntities tL_textWithEntities2, z21 z21Var, eh8 eh8Var, long j) {
        this.a = (byte) 3;
        this.c = tccVar;
        this.d = k97Var;
        this.e = str;
        this.f = tL_textWithEntities;
        this.h = tL_textWithEntities2;
        this.n = z21Var;
        this.r = eh8Var;
        this.b = j;
    }

    public /* synthetic */ ij3(Object obj, Object obj2, Object obj3, long j, byte[] bArr, Object obj4, Object obj5, Object obj6, byte b) {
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
